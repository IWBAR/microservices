CREATE SCHEMA IF NOT EXISTS public;

CREATE TABLE public.document(
    doc_id SERIAL PRIMARY KEY NOT NULL,
    owner_username VARCHAR(255) NOT NULL,
    uuid_of_doc VARCHAR(255) NOT NULL
    );