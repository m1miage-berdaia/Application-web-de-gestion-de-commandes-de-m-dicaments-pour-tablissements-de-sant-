package fr.uga.miage.m1.common.extensions

import reactor.util.function.Tuple2


/**
 * Extension functions for Reactor Tuple types to support Kotlin destructuring.
 * This allows using destructuring syntax like: val (a, b) = tuple instead of tuple.t1, tuple.t2
 */

// Tuple2 destructuring
operator fun <T1, T2> Tuple2<T1, T2>.component1(): T1 = t1
operator fun <T1, T2> Tuple2<T1, T2>.component2(): T2 = t2

