#!/bin/zsh
zmodload zsh/stat  # This enables the 'zstat' command

# 1. Run zstat and pipe to a while loop
zstat -F "%Y-%m-%d %H:%M:%S" +mtime **/*$1*(.OmD) | while read -r line; do
    
    # 2. Extract the file path (first part) and timestamp (everything else)
    # This handles spaces in timestamps correctly
    PATH_TO_ADD="${line% * *}"
    ADD_DATE_TIME="${line#$PATH_TO_ADD }"

    echo "🚀 Committing $PATH_TO_ADD with date '$ADD_DATE_TIME'"

    # 3. Execute your Docker Compose command
    echo "ADD_DATE_TIME=${ADD_DATE_TIME} PATH_TO_ADD=${PATH_TO_ADD} docker compose run --remove-orphans commit-past-file"
    ADD_DATE_TIME="$ADD_DATE_TIME" PATH_TO_ADD="$PATH_TO_ADD" docker compose run -T --remove-orphans commit-past-file < /dev/null || true

done

