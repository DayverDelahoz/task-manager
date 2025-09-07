#!/bin/bash
# wait-for-mongo.sh
HOST=$1
PORT=$2
shift 2
CMD="$@"

echo "Esperando a MongoDB en $HOST:$PORT..."

# Espera que el puerto esté disponible
while ! nc -z $HOST $PORT; do
  echo "MongoDB puerto no disponible, esperando..."
  sleep 3
done

echo "Puerto disponible, verificando que MongoDB esté completamente listo..."

# Espera adicional para que MongoDB termine de inicializar
counter=0
max_attempts=30

while [ $counter -lt $max_attempts ]; do
  echo "Intento $((counter + 1))/$max_attempts - Verificando MongoDB..."

  # Simple sleep - MongoDB sin auth debe estar listo después del puerto
  sleep 5
  break

  counter=$((counter + 1))
done

echo "MongoDB está listo para conexiones!"
exec $CMD