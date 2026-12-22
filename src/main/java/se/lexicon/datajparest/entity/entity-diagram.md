````mermaid
erDiagram
    USERS ||--|| USER_PROFILE : "has one"
    USERS ||--o{ EVENTS : "creates"
    EVENTS ||--o{ EVENT_PARTICIPANTS : "has"
    USERS ||--o{ EVENT_PARTICIPANTS : "attends"

    USERS {
        BIGINT id PK
        VARCHAR email "UNIQUE, NOT NULL"
        VARCHAR full_name "NOT NULL"
        TIMESTAMP create_date "NOT NULL"
    }

    USER_PROFILE {
        BIGINT id PK
        BIGINT user_id FK "UNIQUE (1-1)"
        VARCHAR nickname
        VARCHAR phone_number
        VARCHAR address
        VARCHAR bio
        BLOB profile_image
    }

    EVENTS {
        BIGINT id PK
        VARCHAR title "NOT NULL"
        VARCHAR description
        TIMESTAMP date_time "NOT NULL"
        VARCHAR location
        VARCHAR status
        BIGINT created_by_user_id FK
    }

    EVENT_PARTICIPANTS {
        BIGINT event_id FK
        BIGINT user_id FK
    }

````