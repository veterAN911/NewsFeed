ANDROID_SDK ?= $(HOME)/Library/Android/sdk
ADB := $(if $(wildcard $(ANDROID_SDK)/platform-tools/adb),$(ANDROID_SDK)/platform-tools/adb,adb)
APP_ID := com.veteram.newsfeed

.PHONY: build install run test clean status push

build: ## Сборка приложения; APK в app/build/outputs/apk/debug/
	./gradlew assembleDebug

install: ## Установка на подключённый телефон или запущенный эмулятор
	./gradlew installDebug

run: install ## Запуск приложения (сначала установит, если нужно)
	"$(ADB)" shell monkey -p $(APP_ID) -c android.intent.category.LAUNCHER 1

test: ## Юнит-тесты
	./gradlew testDebugUnitTest

clean: ## Удалить build-артефакты
	./gradlew clean

status: ## git status
	git status

push: ## git add . + commit + push origin main
	git add .
	git commit -m "chore: update"
	git push origin main