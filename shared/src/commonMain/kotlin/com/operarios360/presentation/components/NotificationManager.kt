package com.operarios360.presentation.components

/**
 * Componente para manejo de notificaciones en la aplicación
 */
class NotificationManager {
    
    /**
     * Tipos de notificación
     */
    enum class NotificationType {
        INFO,
        SUCCESS,
        WARNING,
        ERROR
    }
    
    /**
     * Duración de las notificaciones
     */
    enum class NotificationDuration(val milliseconds: Long) {
        SHORT(3000),
        MEDIUM(5000),
        LONG(8000),
        PERSISTENT(-1) // No se oculta automáticamente
    }
    
    /**
     * Datos de una notificación
     */
    data class Notification(
        val id: String,
        val title: String,
        val message: String,
        val type: NotificationType,
        val duration: NotificationDuration = NotificationDuration.MEDIUM,
        val timestamp: Long = System.currentTimeMillis(),
        val actionText: String? = null,
        val onActionClick: (() -> Unit)? = null,
        val isDismissible: Boolean = true,
        val isRead: Boolean = false
    )
    
    /**
     * Estado del administrador de notificaciones
     */
    data class NotificationState(
        val notifications: List<Notification> = emptyList(),
        val unreadCount: Int = 0
    )
    
    private var _state = NotificationState()
    val state: NotificationState get() = _state
    
    /**
     * Muestra una notificación de información
     */
    fun showInfo(title: String, message: String, duration: NotificationDuration = NotificationDuration.MEDIUM) {
        addNotification(
            Notification(
                id = generateId(),
                title = title,
                message = message,
                type = NotificationType.INFO,
                duration = duration
            )
        )
    }
    
    /**
     * Muestra una notificación de éxito
     */
    fun showSuccess(title: String, message: String, duration: NotificationDuration = NotificationDuration.MEDIUM) {
        addNotification(
            Notification(
                id = generateId(),
                title = title,
                message = message,
                type = NotificationType.SUCCESS,
                duration = duration
            )
        )
    }
    
    /**
     * Muestra una notificación de advertencia
     */
    fun showWarning(title: String, message: String, duration: NotificationDuration = NotificationDuration.LONG) {
        addNotification(
            Notification(
                id = generateId(),
                title = title,
                message = message,
                type = NotificationType.WARNING,
                duration = duration
            )
        )
    }
    
    /**
     * Muestra una notificación de error
     */
    fun showError(title: String, message: String, duration: NotificationDuration = NotificationDuration.LONG) {
        addNotification(
            Notification(
                id = generateId(),
                title = title,
                message = message,
                type = NotificationType.ERROR,
                duration = duration
            )
        )
    }
    
    /**
     * Muestra una notificación personalizada
     */
    fun showCustom(notification: Notification) {
        addNotification(notification.copy(id = generateId()))
    }
    
    /**
     * Elimina una notificación específica
     */
    fun dismissNotification(notificationId: String) {
        val updatedNotifications = _state.notifications.filter { it.id != notificationId }
        updateState(updatedNotifications)
    }
    
    /**
     * Marca una notificación como leída
     */
    fun markAsRead(notificationId: String) {
        val updatedNotifications = _state.notifications.map { notification ->
            if (notification.id == notificationId) {
                notification.copy(isRead = true)
            } else {
                notification
            }
        }
        updateState(updatedNotifications)
    }
    
    /**
     * Marca todas las notificaciones como leídas
     */
    fun markAllAsRead() {
        val updatedNotifications = _state.notifications.map { it.copy(isRead = true) }
        updateState(updatedNotifications)
    }
    
    /**
     * Elimina todas las notificaciones
     */
    fun clearAll() {
        updateState(emptyList())
    }
    
    /**
     * Elimina notificaciones leídas
     */
    fun clearRead() {
        val updatedNotifications = _state.notifications.filter { !it.isRead }
        updateState(updatedNotifications)
    }
    
    /**
     * Obtiene notificaciones no leídas
     */
    fun getUnreadNotifications(): List<Notification> {
        return _state.notifications.filter { !it.isRead }
    }
    
    /**
     * Obtiene notificaciones recientes (últimas 24 horas)
     */
    fun getRecentNotifications(): List<Notification> {
        val yesterday = System.currentTimeMillis() - (24 * 60 * 60 * 1000)
        return _state.notifications.filter { it.timestamp >= yesterday }
    }
    
    /**
     * Agrega una nueva notificación
     */
    private fun addNotification(notification: Notification) {
        val updatedNotifications = (_state.notifications + notification)
            .sortedByDescending { it.timestamp }
            .take(50) // Mantener solo las últimas 50 notificaciones
        
        updateState(updatedNotifications)
        
        // Auto-dismiss si no es persistente
        if (notification.duration != NotificationDuration.PERSISTENT) {
            // TODO: Implementar timer para auto-dismiss
            // scheduleAutoDismiss(notification.id, notification.duration.milliseconds)
        }
    }
    
    /**
     * Actualiza el estado de notificaciones
     */
    private fun updateState(notifications: List<Notification>) {
        val unreadCount = notifications.count { !it.isRead }
        _state = NotificationState(
            notifications = notifications,
            unreadCount = unreadCount
        )
    }
    
    /**
     * Genera un ID único para notificaciones
     */
    private fun generateId(): String {
        return "notification_${System.currentTimeMillis()}_${(Math.random() * 1000).toInt()}"
    }
    
    /**
     * Notificaciones predefinidas para la aplicación
     */
    object JobNotifications {
        fun jobApplicationSent(jobTitle: String, company: String): Notification {
            return Notification(
                id = "",
                title = "Aplicación enviada",
                message = "Tu aplicación para $jobTitle en $company ha sido enviada exitosamente.",
                type = NotificationType.SUCCESS
            )
        }
        
        fun jobApplicationStatusChanged(jobTitle: String, status: String): Notification {
            return Notification(
                id = "",
                title = "Estado de aplicación actualizado",
                message = "Tu aplicación para $jobTitle ha sido $status.",
                type = NotificationType.INFO
            )
        }
        
        fun newJobRecommendation(jobTitle: String, company: String): Notification {
            return Notification(
                id = "",
                title = "Nuevo trabajo recomendado",
                message = "Encontramos un trabajo que podría interesarte: $jobTitle en $company.",
                type = NotificationType.INFO,
                actionText = "Ver trabajo"
            )
        }
        
        fun profileUpdated(): Notification {
            return Notification(
                id = "",
                title = "Perfil actualizado",
                message = "Tu perfil ha sido actualizado exitosamente.",
                type = NotificationType.SUCCESS
            )
        }
        
        fun networkError(): Notification {
            return Notification(
                id = "",
                title = "Error de conexión",
                message = "No se pudo conectar al servidor. Verifica tu conexión a internet.",
                type = NotificationType.ERROR,
                duration = NotificationDuration.LONG
            )
        }
    }
}
