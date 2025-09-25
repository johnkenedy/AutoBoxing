package br.com.ada.autoboxing

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

var counter1 by mutableStateOf(0)
var counter2 by mutableIntStateOf(0) // M.I.S.O. - Mutable Integer State Of

/**
 *
We can see the AndroidStudio suggest for us to change to M.I.S.O., so let's understanding why.
So mutableStateOf is the generic way to create a state in compose. But in case of Integer or Float,
The AS ask we to replace with the M.I.S.O..

So why do we have separated function to this types? Is for something called auto-boxing.

Is basic the way we store primitive data types in memory. So the M.I.S.O. just tell the compiler
how this value should be stored, that's like a real primitive dataType. So under the roof, using the M.I.S.O.
we prevents that the integer needs to be converted to a primitive.

It's don't change nothing in the functionality, but helps with performance.

------------------------------------------------------------------------------------------------

RESUME:
The mutableStateOf is a generic function. When you pass 0 (which is an Int primitive),
Kotlin needs to store this state in a way that Compose can observe.

Internally, to make 0 usable in a generic context (where an Object or Any is often expected), auto-boxing occurs.
The primitive int 0 is converted into an Integer object.

The mutableIntStateOf is a specialized version of mutableStateOf specifically designed for Int primitives.

By using mutableIntStateOf, you are explicitly telling Compose and the Kotlin compiler that this
state will always be an Int.

This allows Compose to store and manage this state more efficiently, avoiding the auto-boxing/unboxing overhead.
The value can be stored and manipulated directly as a primitive int under the hood.

------------------------------------------------------------------------------------------------

Auto-boxing is a feature where the Java/Kotlin compiler automatically converts a primitive type
to its corresponding wrapper class when an object is expected.

Unboxing is the reverse: automatically converting a wrapper class object back to its primitive
type when a primitive value is expected.

 */