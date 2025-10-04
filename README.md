The Bridge pattern is a structural design pattern that separates an abstraction from its implementation so that the two can evolve independently
Instead of binding a high-level concept directly to a specific implementation, the abstraction keeps a reference to an interface that represents the implementation

This allows you to change or extend either side — the abstraction or the implementation - without affecting the other
In practice, Bridge is useful when a class hierarchy has multiple independent dimensions of variation that would otherwise cause an explosion of subclasses

In this project, the pattern is illustrated through the relationship between drivers and karts
drivers represent the abstraction layer, and karts represent the implementation layer
Each driver can use any type of kart, demonstrating how Bridge enables flexible composition instead of rigid inheritance
