# Bideo-Defentsa Gida (Azterketa Pausoz Pauso)

Gida honek 5 minutuko bideo-defentsa prestatzen lagunduko dizu, azterketako 2. ataleko baldintza guztiak betez.

## 1. Akatsen analisia (1-2 minutu)
Erakutsi kodean egin dituzun zuzenketak.
- **1. Akatsa (Zer azaldu)**: "Hasieran, `Dokumentala` klasea sortzean, `Reproduzigarri` interfazea ezartzea ahaztu zait. Honek arazo bat sortuko luke `Plataforma` klasean edukiak erreproduzitzean, programa `ClassCastException` baten bidez geratuko litzatekeelako `(Reproduzigarri) aurkitua` motako cast-a egitean."
- **1. Zuzenketa**: Erakutsi `public class Dokumentala extends EdukiMultimedia implements Reproduzigarri` lerroa eta azaldu zergatik den beharrezkoa: "Interfazea ezartzea ezinbestekoa da polimorfismoa bermatuko dela ziurtatzeko. Horrela soilik tratatu ahal izango dugu `Dokumentala` motako objektu bat `Reproduzigarri` interfazea bezala exekuzio errore barik."

- **2. Akatsa (Zer azaldu)**: "Programa exekutatzean konturatu naiz eduki batzuen `id` atributua ez zela ondo eguneratzen, klase umeetan (adibidez, `Filma` edo `Telesaila`) atributua berriro definitu nuelako guraso klasean egon arren."
- **2. Zuzenketa**: Erakutsi nola ezabatu duzun `id` atributua klase umeetan, soilik hedatzen. Azaldu: "Guraso klasean (`EdukiMultimedia`) definituta dagoenez, ez da umeetan berriz sortu behar (Variable hiding deiturikoa agertzen da bestela). Kenduta, herentziaren printzipioa ondo aplikatzen da, kode-bikoizketa saihestuz eta mantentze-lanak erraztuz."

## 2. Debugger-aren erabilera eta Polimorfismoa (2 minutu)
- **Breakpoint-a jartzea**: Jarri breakpoint bat `Plataforma.java` fitxategian, `Irabaziak()` metodoaren barruan (adibidez, `batura += edukiak[i].kostua();` lerroan).
- **Prozesua erakutsi**:
    1. Exekutatu programa "Debug" moduan.
    2. Menuan 5. aukera hautatu (`Irabaziak`).
    3. Programak breakpoint-ean gelditu behar du.
    4. "Step Into" (F7 edo F8) sakatuz, erakutsi nola `kostua()` metodoa deitzean programa `Filma` edo `Telesaila` klaseko metodo espezifikora "jauzi" egiten duen.
- **Azalpen Teoretikoa**: "Hau **Polimorfismoari** esker gertatzen da. Objektua `EdukiMultimedia` motako array batean egon arren, Java-k exekuzio-denboran (runtime) badaki objektu bakoitzaren mota erreala zein den eta bakoitzari dagokion metodoa exekutatzen du."

## 3. Aldaketa zuzenean (1-2 minutu)
- **Hasierako egoera**: Exekutatu programa eta erakutsi `Irabaziak()` (5. aukera) emaitza (lehenetsitako datuekin).
- **Kodea aldatu**: Bideoan ikusten den bitartean, joan `Filma.java` klasera eta aldatu `double k = 3.99;` lerroa `double k = 5.00;` jarriz.
- **Eragina erakutsi**: Gorde fitxategia, exekutatu programa berriro eta hautatu 5. aukera. Azaldu emaitzaren aldaketa (prezio basea igotzean, irabazi totalak ere igo direla).

---

### Ebaluazio-Errubrika betetzeko aholkuak:
*   **POO**: Ziurtatu `extends` eta `implements` hitzak ondo erabiltzen dituzula eta ondo ahoskatzen dituzula.
*   **Hizkuntza**: Erabili aldagai-izen deskriptiboak (lehendik egin dugun bezala: `izenburua`, `kostua`, `gaia`).
*   **Ordena**: Mantendu pantaila garbi, behar ez dituzun fitxategiak itxi.
