FROM alpine/git
RUN apk add --no-cache gnupg
ENTRYPOINT ["git"]

