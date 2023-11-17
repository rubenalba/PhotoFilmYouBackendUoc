#! /bin/bash

echo  "   ___                                         _   _       _               "
echo  "  |_ _|  _ __   __   __   ___   _ __     ___  (_) | |__   | |   ___   ___  "
echo  "   | |  | '_ \  \ \ / /  / _ \ | '_ \   / __| | | | '_ \  | |  / _ \ / __| "
echo  "   | |  | | | |  \ V /  |  __/ | | | | | (__  | | | |_) | | | |  __/ \__ \ "
echo  "  |___| |_| |_|   \_/    \___| |_| |_|  \___| |_| |_.__/  |_|  \___| |___/ "
echo  "                                                                           "
echo ""

#echo "Packaging Catalogue"
#echo ""
#./mvnw -f catalog/pom.xml package -DskipTests
#echo ""
#echo "Packaging Notification"
#echo ""
#./mvnw -f notification/pom.xml package -DskipTests
#echo ""
#echo "Packaging user"
#echo ""
#./mvnw -f user/pom.xml package -DskipTests

docker-compose up -d

./mvnw spring-boot:start -f user/pom.xml
#./mvnw spring-boot:run -f catalog/pom.xml
#./mvnw spring-boot:run -f notification/pom.xml