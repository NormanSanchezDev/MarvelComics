package dev.normansanchez.mc_core.generics

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface MVI<STATE, EFFECT, EVENT> : MVIContractEvent<EVENT> {
    val state: StateFlow<STATE>
    val effect: Flow<EFFECT>
}

fun interface MVIContractEvent<EVENT> {
    fun event(event: EVENT)
}
