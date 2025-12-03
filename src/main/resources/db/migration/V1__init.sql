CREATE TABLE services (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          description TEXT,
                          price NUMERIC(10,2)
);

CREATE TABLE appointments (
                              id SERIAL PRIMARY KEY,
                              client_name VARCHAR(255) NOT NULL,
                              phone VARCHAR(50),
                              email VARCHAR(255),
                              service_id INTEGER REFERENCES services(id),
                              date DATE NOT NULL,
                              time TIME NOT NULL,
                              created_at TIMESTAMP DEFAULT NOW()
);
