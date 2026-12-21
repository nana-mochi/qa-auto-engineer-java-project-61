run-dist:
	./build/install/app/bin/app

setup:
	chmod +x gradlew
	./gradlew clean install