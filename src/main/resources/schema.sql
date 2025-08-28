create table books(
    book_id UUID primary key,
    title varchar not null,
    author varchar not null,
    isbn varchar not null unique
);
