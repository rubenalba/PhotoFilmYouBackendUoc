#! /bin/bash

echo  "   ___                                         _   _       _               "
echo  "  |_ _|  _ __   __   __   ___   _ __     ___  (_) | |__   | |   ___   ___  "
echo  "   | |  | '_ \  \ \ / /  / _ \ | '_ \   / __| | | | '_ \  | |  / _ \ / __| "
echo  "   | |  | | | |  \ V /  |  __/ | | | | | (__  | | | |_) | | | |  __/ \__ \ "
echo  "  |___| |_| |_|   \_/    \___| |_| |_|  \___| |_| |____/  |_|  \___| |___/ "
echo  "                                                                           "
echo ""

./mvnw spring-boot:stop -f notification/pom.xml &
./mvnw spring-boot:stop -f catalog/pom.xml &
./mvnw spring-boot:stop -f user/pom.xml &

docker-compose down  -v