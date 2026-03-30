FROM alpine:latest

RUN apk add --no-cache sqlite

WORKDIR /sqlite-data
CMD ["sqlite3", "/data/mydb.db"]