# SOLID Principle
These are the design principles for clean, maintainable, Flexible and Scalable code.

SOLID is acronym for Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion

Single Responsibility - A class should have only one reason to change. Each class has one job and changes are isolated.
Open/Closed - Open for extension but close for modification (new feature addition is allowed but existing feature should be closed for modification)
Liskov Substitution - Subclass must be replaceable with their parent class without breaking the behavior. The subclass should be able to incorporate all the behaviors of the parent class.
Interface Segregation - Client should not be forced to depend on the method they do not use. Hence small contracts should be created.
Dependency Inversion - High level module should not depend on low level module. Both should depend on abstraction. There should not be tight coupling between services.


Demoed the SOLID principle using RMM as example.

SRP ===>	Telemetry processing ===>	Separate validation, persistence and alerting
OCP ===>	Monitoring metrics ===>	Add new metric monitors without modifying existing code
LSP ===>	Endpoint remote actions	===> Child implementations must honour parent contracts
ISP ===>	RMM agent capabilities ===>	Split large interfaces into smaller interfaces
DIP ===>	Alert notifications ===>	Depend on abstractions, not concrete notification services

