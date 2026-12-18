## M2 · Local stack with Docker Compose (2026-12-16 to 2026-12-18)

**Built:** compose.yaml with four services: Postgres (pgvector:pg17),
Redis 8, Kafka 4.4.0 in KRaft mode, and Kafka UI. Postgres and Kafka
keep data in named volumes. Every service has a healthcheck, and
Kafka UI waits for Kafka with `depends_on: service_healthy`. README
has a one-command stack run.

**What broke:**
- Running Postgres without `-v` left orphaned volumes, because the
  image declares a VOLUME, so each new `docker run` created a new
  anonymous volume and left the old one unused. Found them with
  `docker volume ls` and cleaned up with `docker volume prune`.
- Kafka crashed with AccessDenied on the new volume, because Kafka
  runs as `appuser` but the folder it tried to write to was owned by
  root. Fixed by setting `KAFKA_LOG_DIRS: /var/lib/kafka/data`, a path
  the image owns as `appuser`, and mounting the volume at that path.
- Typos in Kafka env names (`KAFKA_LOGS_DIRS`, `..._LISTENER_NAME`)
  failed silently, because Kafka ignores env names it doesn't
  recognise and gives no warning. Caught by comparing my file line
  by line against the source.
- Kafka UI couldn't reach Kafka with `localhost:9092`, because inside
  the Kafka UI container `localhost` means Kafka UI itself. Fixed with
  the service name and the INTERNAL port: `kafka:29092`.
- Kafka UI showed a blank page while the logs said "Started".
  Checked the status and logs before changing anything; the app was
  fine, and a hard refresh fixed it.

**Decided:** pinned image tags instead of `latest`, because `latest`
can change without warning; a pinned tag gives everyone, including
CI, the same version, and upgrades happen only when I choose.
pgvector image so RAG search needs no extra database. KRaft instead
of ZooKeeper, because ZooKeeper is removed in Kafka 4 and one
container can be both broker and controller. kafbat/kafka-ui to see
topics and messages, because the old provectus image is abandoned.

**Next time I'd:** read the logs and the source before changing
anything, compare config line by line before running it, and know
why each command and flag is there before I use it.