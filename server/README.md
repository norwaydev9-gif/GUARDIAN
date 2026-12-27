# RustDesk Server OSS for GUARDIAN

This folder deploys the official RustDesk Server OSS components (hbbs and hbbr).
It does not itself add RustDesk client support to the GUARDIAN Android app.
The app currently has no compatible RustDesk client engine, so this server
configuration alone does not create a GUARDIAN session.

## Requirements

- A public Linux VPS with a stable public IP or DNS name.
- Docker Engine and Docker Compose plugin.
- Firewall access to the ports below.
- A persistent backup of ./data; it contains server identity/key material.

## Deploy

From this directory:

1. Copy .env.example to .env.
2. Set RELAY_SERVER to the public host name or IP and port 21117.
3. Start services with docker compose up -d.
4. Inspect logs with docker compose logs -f hbbs hbbr.
5. Back up data/id_ed25519 and data/id_ed25519.pub securely. Share only the
   public key with clients; never publish the private key.
6. Configure each genuine RustDesk client with the ID server address and
   public key shown by the server.

## Firewall

For the normal OSS client, allow TCP 21115, TCP and UDP 21116, and TCP 21117.
TCP 21118 and 21119 are only needed for WebSocket/web-client deployments.
TCP 21114 is a Pro web-console port and is not required for OSS.

## Security and operations

- Keep the server OS and Docker images updated; consider pinning a tested image
  version or digest for production rather than blindly tracking latest.
- Restrict SSH and administrative access. Monitor logs and resource usage.
- Preserve the data directory across container recreation and upgrades.
- Never commit .env, server private keys, or backups to Git.
- A successful container start does not prove Internet connectivity. Test with
  two real devices on different networks.

Official references:
- https://rustdesk.com/docs/en/self-host/rustdesk-server-oss/docker/
- https://rustdesk.com/docs/en/self-host/
- https://github.com/rustdesk/rustdesk-server

RustDesk Server OSS is upstream software. Follow its license and notices.
