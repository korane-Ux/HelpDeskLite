package fr.estiam.helpdesklite.model

object TicketRules {
    fun canTransition(from: Status, to: Status): Boolean =
        (from == Status.OPEN && to == Status.IN_PROGRESS) ||
            (from == Status.IN_PROGRESS && to == Status.RESOLVED)

    /** HIGH, then MEDIUM, then LOW. sortedBy is stable, so ties keep their order. */
    fun sortByPriority(tickets: List<SupportTicket>): List<SupportTicket> =
        tickets.sortedBy { rank(it.priority) }

    private fun rank(priority: Priority): Int = when (priority) {
        Priority.HIGH -> 0
        Priority.MEDIUM -> 1
        Priority.LOW -> 2
    }
}
