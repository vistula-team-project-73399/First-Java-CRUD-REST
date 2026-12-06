# First-Java-CRUD-REST

Spring Boot + Vaadin CRUD application extended with a RESTful API and collaborative statistics endpoint.

- **Student ID:** `73399`
- **Collaborator Student ID:** `73687`

## REST API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/customers` | Retrieve all customers (supports optional `?name=` filter) |
| `GET` | `/api/customers/{id}` | Retrieve a customer by ID |
| `POST` | `/api/customers` | Create a new customer (`201 Created`) |
| `PUT` | `/api/customers/{id}` | Update an existing customer |
| `DELETE` | `/api/customers/{id}` | Delete a customer (`204 No Content`) |
| `GET` | `/api/info` | Application metadata and student ID |
| `GET` | `/api/customers/statistics` | Customer statistics (contributed via PR by `73687`) |

## Running the Application

```bash
./mvnw spring-boot:run

```

Screenshots of the running UI, REST endpoints, and merged Pull Requests are available in the [`doc/`](./doc) directory.
