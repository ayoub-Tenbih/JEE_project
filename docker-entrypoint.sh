#!/bin/bash
set -e
# Railway injects PORT; make Tomcat listen on it
if [ -n "$PORT" ]; then
  sed -i "s/port=\"8080\"/port=\"$PORT\"/" "$CATALINA_HOME/conf/server.xml"
fi
exec catalina.sh run
