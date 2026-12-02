# Csapó Állateledel Webáruház

Szakdolgozati projekt keretében készülő webáruház alkalmazás, amely állateledelek és felszerelések böngészését, szűrését, valamint kosárba helyezését teszi lehetővé.

## Felhasznált technológiák
* **Backend:** Java, Spring Boot (Spring Web, Spring Data JPA)
* **Frontend:** HTML5, CSS3, Thymeleaf sablonmotor
* **Adatbázis:** MySQL / MariaDB
* **Build eszköz:** Maven

## Jelenleg megvalósított funkciók
* Termékek listázása és szűrése állatfajta és termékkategória szerint
* Session-alapú bevásárlókosár kezelése (termék hozzáadása, mennyiség növelése, tétel törlése, részösszegek és végösszeg számítása)
* Reszponzív felhasználói felület és alap oldalszerkezet (Kezdőlap, Termékek, Elérhetőség, Fiók, Kosár)

## Telepítési és indítási útmutató

1. **Repozitórium klónozása:**
   ```bash
   git clone [https://github.com/ejebono/csapoallateledel.git](https://github.com/ejebono/csapoallateledel.git)
   cd csapoallateledel
