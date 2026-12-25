# 26.4 port status (from 1.5.3)
- Ported, NOT compiled: build files and src/main (server side).
- Not ported: src/client (still 1.21.5/Yarn, excluded from the build) and src/gametest.
- The client entrypoint and mixins are removed from fabric.mod.json; restore them with the client port.
- The jar from this stage is not playable: nothing on the client opens the painter.

Build with Java 25: ./gradlew build
