package dev.normansanchez.mc_core.generics

interface UseCase<REQUEST, RESPONSE> {
    suspend operator fun invoke(request: REQUEST): RESPONSE
}
