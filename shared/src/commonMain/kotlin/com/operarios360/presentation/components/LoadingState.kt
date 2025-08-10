package com.operarios360.presentation.components

/**
 * Componente para mostrar estados de carga y error
 */
class LoadingState {
    
    /**
     * Estados posibles de carga
     */
    sealed class State {
        object Idle : State()
        object Loading : State()
        data class Success<T>(val data: T) : State()
        data class Error(val message: String, val throwable: Throwable? = null) : State()
    }
    
    /**
     * Estado de carga con datos
     */
    data class LoadingStateData<T>(
        val state: State = State.Idle,
        val data: T? = null,
        val isRefreshing: Boolean = false
    ) {
        val isLoading: Boolean
            get() = state is State.Loading
            
        val isError: Boolean
            get() = state is State.Error
            
        val isSuccess: Boolean
            get() = state is State.Success<*>
            
        val errorMessage: String?
            get() = (state as? State.Error)?.message
    }
    
    /**
     * Maneja transiciones de estado de carga
     */
    fun <T> handleLoadingState(
        currentState: LoadingStateData<T>,
        newState: State,
        preserveData: Boolean = true
    ): LoadingStateData<T> {
        return when (newState) {
            is State.Loading -> currentState.copy(
                state = newState,
                isRefreshing = currentState.data != null
            )
            is State.Success<*> -> currentState.copy(
                state = newState,
                data = newState.data as? T ?: currentState.data,
                isRefreshing = false
            )
            is State.Error -> currentState.copy(
                state = newState,
                data = if (preserveData) currentState.data else null,
                isRefreshing = false
            )
            is State.Idle -> currentState.copy(
                state = newState,
                isRefreshing = false
            )
        }
    }
}
