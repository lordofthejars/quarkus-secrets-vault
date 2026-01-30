


# Instructions

podman run --rm --cap-add=IPC_LOCK -e VAULT_ADDR=http://localhost:8200 -e VAULT_DEV_ROOT_TOKEN_ID=root -p 8200:8200 -ti --name=dev-vault hashicorp/vault:1.15.2

podman exec -it dev-vault sh
export VAULT_TOKEN=root
vault kv put secret/myapps/catrest/config cat-apikey=sk-test-9f8c7a6b5d4e3c2a1f00000000000000
