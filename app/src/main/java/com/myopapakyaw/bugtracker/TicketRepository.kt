package com.myopapakyaw.bugtracker



// Mock Retrofit Interface for the assignment requirements
interface ApiService {
    // @GET("tickets")
    // suspend fun getRemoteTickets(): List<Ticket>
}

class TicketRepository(private val dao: TicketDao) {

    val allTickets = dao.getAllTickets()

    suspend fun addTicket(ticket: Ticket) {
        // 1. Save locally
        dao.insertTicket(ticket)

        // 2. Attempt to sync with Retrofit (Simulated)
        try {
            // apiService.uploadTicket(ticket)
            dao.insertTicket(ticket.copy(isSynced = true)) // Mark as synced
        } catch (e: Exception) {
            // If failed, it stays isSynced = false. WorkManager retry would go here.
        }
    }
}