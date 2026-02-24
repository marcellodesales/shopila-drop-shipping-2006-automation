#!/bin/zsh
setopt null_glob     # unmatched globs expand to nothing (no error)
zmodload zsh/stat

needle="$1"
if [[ -z "$needle" ]]; then
  # no filter: all regular files
  files=( **/*(.OmD) )
else
  # treat $1 literally even if it contains $ or other glob chars
  pattern="**/*${(q)needle}*(.OmD)"
  files=( ${~pattern} )
fi

zstat -F "%Y-%m-%d %H:%M:%S" +mtime -- $files | while read -r line; do
  PATH_TO_ADD="${line% * *}"
  ADD_DATE_TIME="${line#$PATH_TO_ADD }"

  echo "💾 Wlll commit file $PATH_TO_ADD with date '$ADD_DATE_TIME'"
done

zstat -F "%Y-%m-%d %H:%M:%S" +mtime -- $files | while read -r line; do
  PATH_TO_ADD="${line% * *}"
  ADD_DATE_TIME="${line#$PATH_TO_ADD }"

  echo "Committing $PATH_TO_ADD with date '$ADD_DATE_TIME'"
  ADD_DATE_TIME="$ADD_DATE_TIME" PATH_TO_ADD="'$PATH_TO_ADD'" \
    docker compose run -T --remove-orphans commit-past-file < /dev/null || true
done


