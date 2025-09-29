-- notes table with tsvector column and gin index
CREATE TABLE IF NOT EXISTS notes (
    id bigserial PRIMARY KEY,
    quote text,
    author text,
    book text,
    tags text,
    tsv tsvector GENERATED ALWAYS AS (
        to_tsvector('english', coalesce(quote, '') || ' ' || coalesce(author, '') || ' ' || coalesce(book, '') || ' ' || coalesce(tags, ''))
    ) STORED
);

-- gin index for full text search
CREATE INDEX IF NOT EXISTS idx_notes_tsv_gin ON notes USING GIN(tsv);