Choose an abstract class when:
- Multiple related classes need shared instance state.
- They need common initialization through constructors.
- They share common implementations.
- They need to follow a controlled workflow (like our payment pipeline).
- Subclasses must implement certain specific behaviours.


  Choose an interface when:
- Different classes need to follow the same contract.
- They may belong to completely different class hierarchies.
- You want to represent a capability rather than a shared foundation.
- You want a class to implement multiple independent contracts.

Abstract class
Object-oriented inheritance

"I am providing a common base for objects that share state and behaviour."


Interface
Contract-oriented design

"I am defining what an object must be capable of doing, regardless of its parent class."