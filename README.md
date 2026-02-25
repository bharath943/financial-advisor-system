# Financial Advisor Management System

Spring Boot + JPA implementation for managing:

- Financial Advisors
- Clients
- Portfolios
- Securities

Relationships:
FinancialAdvisor (1) -> (N) Client
Client (1) -> (1) Portfolio
Portfolio (1) -> (N) Security
