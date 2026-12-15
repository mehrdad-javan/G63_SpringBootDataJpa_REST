````mermaid
erDiagram
    USERS ||--|| USER_PROFILE : "has one"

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

````