# Shopila Corporation - Process Automation

This is how we were able to create one of the first versions of Drop Shipping online: grabbing prices
from Amazon, eBay, PriceGrabber, and creating our own website with data provided by Vendors. This was
automated between Jun 2005 and Dec 2006 and executed by a cronjob daily.

# How did I create the commits in the past?

* The hacking steps are documented in the Dockerfile of the repo
  * First creating GPG keys back in time to avoid errors of trust
* Then, reading the file information based on its creation
  * Then automating the process with it

# Setup

## Generating GPG Keys

* Just executing the creting of them locally in a GPG data store in a container
  * But storing the key locally in the host

```console
$ docker compose run --remove-orphans create-gpg-key
 ✔ Container process-automation-create-gpg-key-run-10836dbc818b  Removed                                                                                             0.0s
🗓️ Set date to 2003-12-28 22:00:30
Sun Dec 28 22:00:30 UTC 2003
ADD_DATE_TIME=2003-12-28 22:00:30
GNUPGHOME=/tmp/gpg-safe
GPG_KEY_GEN_FILE=/root/.ssh/container-2003-key.asc
HOME=/root
HOSTNAME=a966761fbff3
PATH=/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin
PWD=/Users/marcellodesales/dev/github.com/marcellodesales/shipila-drop-shipping-2006-automation/resource/testing/process-automation
SHLVL=1
TERM=xterm
🚨 Set fail fast
⛭ Creating the params for the key
------------------
%no-protection
Key-Type: RSA
Key-Length: 4096
Subkey-Type: RSA
Subkey-Length: 4096
Name-Real: Marcello DeSales
Name-Email: marcello.desales@gmail.com
Expire-Date: 0
%commit
------------------
✨ Generating gpg key from param /tmp/gpg-gen-params at /root/.ssh/container-2003-key.asc
gpg: keybox '/tmp/gpg-safe/pubring.kbx' created
gpg: /tmp/gpg-safe/trustdb.gpg: trustdb created
gpg: directory '/tmp/gpg-safe/openpgp-revocs.d' created
gpg: revocation certificate stored as '/tmp/gpg-safe/openpgp-revocs.d/D0F49CB7AAFA562A1E06624FCD324B132EFF3932.rev'
* Verify the list of GPG keys
gpg: checking the trustdb
gpg: marginals needed: 3  completes needed: 1  trust model: pgp
gpg: depth: 0  valid:   1  signed:   0  trust: 0-, 0q, 0n, 0m, 0f, 1u
/tmp/gpg-safe/pubring.kbx
-------------------------
pub   rsa4096/CD324B132EFF3932 2003-12-28 [SCEAR]
      D0F49CB7AAFA562A1E06624FCD324B132EFF3932
uid                 [ultimate] Marcello DeSales <marcello.desales@gmail.com>
sub   rsa4096/23AADAC9A8719611 2003-12-28 [SEA]

🔑 Selecting the key from the GPG
* Public Key ID for git signing: CD324B132EFF3932 stored at /root/.ssh/container-2003-key.asc.key
******* ATTENTION: Run gpg --import /root/.ssh/container-2003-key.asc to verify the key locally
******* ATTENTION: Trust the key 'echo -e "5\ny\n" | gpg --batch --command-fd 0 --expert --edit-key CD324B132EFF3932 trust'
******* ATTENTION: Import this public key in Github to verify it remotely
------------------------------

-----BEGIN PGP PUBLIC KEY BLOCK-----

mQINBD/vUn4BEADbT7s3O1ZREErGsjYel+mjdMbeQiY4zGLr+0JZZi64OJu8z2l6
2DVm8u/qnuQ2brE71Fw2k48tY/LZzfbEqu8j6Sfx/vSkkSeLUJplAUtG30pRtoKD
ggM1YR7977xqg41l9eWxw4lzCkfWtb9FLVRh4hamoYMeOdga1R1t99EUc9Qp9hAx
...
...
fvrGnPQsqQek25Jto8U+K1cbIMllxdINDQa2tV8gJR+hfsOokMmlJU6bM9je2tkT
h+f6xeRoaX503JSboh4n++nQApHHlWdcZ4mPj3/V4csAFFTnQGLyZtvJNYOWE39d
UeuoVmFLzQ/Jhw/PBnM2cXYI6JSLfCbuUyOSBg2qaPFkCp3U6e9NZZSVvBJm5ubZ
pNXv
=vX4H
-----END PGP PUBLIC KEY BLOCK-----

------------------------------
******** RESET REPO?
1. Remove the current repo

rm -rf .git && git init . && git checkout -b main

2. Run the command below providing the params

ADD_DATE_TIME="2003-12-28 22:00:30" PATH_TO_ADD=lib/jakarta-oro-2.0.8.jar docker compose run --remove-orphans commit-past-file
```

## Trusting the generated key before

* Just executing the suggested commands above

```console
$ gpg --import ~/.ssh/container-2003-key.asc
gpg: key 804C70D3A3D8E74A: public key "Marcello DeSales <marcello.desales@gmail.com>" imported
gpg: key 804C70D3A3D8E74A: secret key imported
gpg: Total number processed: 1
gpg:               imported: 1
gpg:       secret keys read: 1
gpg:   secret keys imported: 1
```

* Then, trust the key

```console
$ echo -e "5\ny\n" | gpg --batch --command-fd 0 --expert --edit-key 804C70D3A3D8E74A trust
Secret key is available.

gpg: checking the trustdb
gpg: marginals needed: 3  completes needed: 1  trust model: pgp
gpg: depth: 0  valid:   3  signed:   0  trust: 0-, 0q, 0n, 0m, 0f, 3u
gpg: next trustdb check due at 2038-01-03
sec  rsa4096/804C70D3A3D8E74A
     created: 2003-12-28  expires: never       usage: SCEAR
     trust: unknown       validity: unknown
ssb  rsa4096/805C72C1C633AB4E
     created: 2003-12-28  expires: never       usage: SEA
[ unknown] (1). Marcello DeSales <marcello.desales@gmail.com>

sec  rsa4096/804C70D3A3D8E74A
     created: 2003-12-28  expires: never       usage: SCEAR
     trust: unknown       validity: unknown
ssb  rsa4096/805C72C1C633AB4E
     created: 2003-12-28  expires: never       usage: SEA
[ unknown] (1). Marcello DeSales <marcello.desales@gmail.com>

Please decide how far you trust this user to correctly verify other users' keys
(by looking at passports, checking fingerprints from different sources, etc.)

  1 = I don't know or won't say
  2 = I do NOT trust
  3 = I trust marginally
  4 = I trust fully
  5 = I trust ultimately
  m = back to the main menu


sec  rsa4096/804C70D3A3D8E74A
     created: 2003-12-28  expires: never       usage: SCEAR
     trust: ultimate      validity: unknown
ssb  rsa4096/805C72C1C633AB4E
     created: 2003-12-28  expires: never       usage: SEA
[ unknown] (1). Marcello DeSales <marcello.desales@gmail.com>
Please note that the shown key validity is not necessarily correct
unless you restart the program.
```

## Generating Commits in the past

* Clean the dir locally from Git

```console
$ rm -rf .git && git init . && git checkout -b main
```

* Executing the command for that


