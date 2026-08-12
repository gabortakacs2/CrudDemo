1. Projekt neve
A   settings.gradle.kts fájlban módosítsd a projekt nevét:
•
Fájl:   settings.gradle.kts
•
Mit keress: rootProject.name = "StarterAndroidProject"
•
Mire írd át: Pl. rootProject.name = "CrudDemo"
2. Alkalmazás látható neve
Az alkalmazás neve, ami a telefonon megjelenik az ikon alatt:
•
Fájl:   strings.xml
•
Mit keress: <string name="app_name">StarterAndroidProject</string>
•
Mire írd át: Pl. <string name="app_name">My CRUD App</string>
3. Application ID és Namespace
Ez azonosítja az appodat a Google Play-en és a rendszerben.
•
Fájl:   app/build.gradle.kts
•
Módosítandók:
◦
namespace = "com.example.starterandroidproject"
◦
applicationId = "com.example.starterandroidproject"
•
Javaslat: Írd át valami egyedire, pl. com.sajatneved.cruddemo.
4. Package struktúra (Haladóbb)
Ha átírtad a namespace-t a gradle fájlban, érdemes a forráskódot is átmozgatni a megfelelő mappákba.
•
Jelenleg itt vannak a fájlok: app/src/main/java/com/example/starterandroidproject/
•
Ha a csomagnevet átírod, a mappákat is át kell nevezned, és a fájlok tetején lévő package ... sorokat is frissítened kell.
