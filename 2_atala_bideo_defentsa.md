# 2. ATALA: BIDEO-DEFENTSA (DERRIGORREZKOA)

## Enuntziatua

5 minutu inguruko bideo bat grabatu behar duzu (Loom, Flipgrid edo antzekoekin) honako hau azalduz (Bideoa zuen drive-ra igo eta linka partekatu):

![2. Atala - Bideo Defentsa enuntziatua](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ekintza_gehigarria_bideoa.png)

---

## Ebaluazio Irizpideak

### Oinarrizko Errubrika (Bikain maila 9-10)

![Ebaluazio errubrika orokorra](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ebaluazioa_bikain.png)

### Ekintza Gehigarriko Errubrika

![Ebaluazio errubrika ekintza gehigarria](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ebaluazioa_ekintza_gehigarria.png)

> [!IMPORTANT]
> **Polimorfismoa (Bideoa)** irizpideak **4 puntuko** pisua du. Hau da nota altuena lortzen duen irizpidea — debugger-aren erabilera eta azalpena ezinbestekoak dira.

---

## 1. Akatsen Analisia (1-2 minutu)

Bideoan erakutsi kodean egin dituzun zuzenketak. Hemen bi akats nagusi identifikatu eta zuzendu dira, azterketa egiterakoan benetan egin nituen akatsak oinarri hartuta:

### 1.1 Lehenengo Akatsa (Kontzeptuala): `balorazioak` atributua `int` bezala definitu `int[]` array beharrean

**Zer gertatu zen:**
Azterketan, `EdukiMultimedia` klase abstraktuan `balorazioak` atributua `int` (zenbaki soil) bezala definitu nuen, `int[]` (osoko zenbakien array-a) beharrean. Hau **akats kontzeptual larria** da, enuntziatuak argi esaten duelako balorazioak osoko zenbakien array bat izan behar duela (1etik 5era, gehienez 100 balorazio). Zenbaki soil bat erabiliz, ezinezkoa da erabiltzaile desberdinen balorazioak gordetzea eta batezbestekoa kalkulatzea.

**Kodea ZUZENDU AURRETIK (nire azterketa gaizki eginda):**
```java
// ❌ GAIZKI — balorazioak int soil bezala, ez array bezala!
public abstract class EdukiMultimedia {
    protected String izenburua;
    protected String zuzendaria;
    protected int argitaratzeUrtea;
    protected int iraupenaMinutuak;
    protected String adinKalifikazioa;
    protected int balorazioak;       // ← AKATS KONTZEPTUALA! int soil bat da
    protected int balorazioKopurua;

    // Konstruktorean ere int bezala jasotzen du:
    public EdukiMultimedia(..., int balorazioak, int balorazioKopurua) {
        this.balorazioak = balorazioak;  // Balorazio bakarra gorde dezake!
        this.balorazioKopurua = balorazioKopurua;
    }
}
```

**Kodea ZUZENDU ONDOREN:**
```java
// ✅ ONDO — balorazioak int[] array bezala, balorazio ugari gordetzeko
public abstract class EdukiMultimedia {
    private String izenburua;
    private String zuzendaria;
    private int argitaratzeUrtea;
    private int iraupena;
    private String adinKalifikazioa;
    private int[] balorazioak;       // ← ZUZENDUTA! Array-a, gehienez 100 balorazio
    private int balorazioKopurua;    // Kontadorea, zenbat balorazio dauden

    public EdukiMultimedia(String izenburua, String zuzendaria, int argitaratzeUrtea,
                           int iraupena, String adinKalifikazioa) {
        // ...
        this.balorazioak = new int[100];  // 100 tamainako array-a sortzen dugu
        this.balorazioKopurua = 0;        // Hasieran 0 balorazio
    }
}
```

> [!WARNING]
> **Zergatik da akats kontzeptual larria?**
> - `int balorazioak` erabiltzean, **balorazio bakarra** gorde dezakegu. Erabiltzaile batek 5 ematen badu, hurrengo erabiltzaileak 3 ematen badu — lehenengo balorazioa galduko da.
> - `int[] balorazioak` erabiltzean, **100 balorazio independente** gorde daitezke array batean, eta `balorazioKopurua` kontadoreak zenbat posizio beteta dauden kontrolatzen du.
> - Array-a gabe, `balorazioa()` batezbesteko-metodoa ezin da kalkulatu — ez dago daturik iteratzeko.
>
> Gainera, gaizki egindako kodean `balorazioaGehitu()` eta `balorazioa()` (batezbestekoa kalkulatzeko) metodoak **falta dira** — inplementatu gabe daude. Horrela, funtzionalitatearen zati handi bat ez du funtzionatzen.

**Zuzenketaren ondorioa — `balorazioaGehitu()` eta `balorazioa()` metodoak:**

```java
// Array-arekin bakarrik posible da metodo hauek inplementatzea:

public void balorazioaGehitu(int puntuak) {
    if (balorazioKopurua < 100 && puntuak >= 1 && puntuak <= 5) {
        balorazioak[balorazioKopurua] = puntuak;  // Array-an gehitu posizio egokian
        balorazioKopurua++;                        // Kontadorea eguneratu
    }
}

public double balorazioa() {
    if (balorazioKopurua == 0) return 0.0;
    int batura = 0;
    for (int i = 0; i < balorazioKopurua; i++) {   // Array-a errekorritu
        batura += balorazioak[i];
    }
    return (double) batura / balorazioKopurua;      // Batezbestekoa kalkulatu
}
```

> [!NOTE]
> **Akats mota**: Kontzeptuala — Array-en ulermena. Enuntziatuak argi esaten du: *"Erabiltzaileen balorazioak: osoko zenbakien array bat (1etik 5era), gehienez 100 balorazio"*. `int` soil bat ez da nahikoa datu-multzo bat gordetzeko, `int[]` behar da.

---

### 1.2 Bigarren Akatsa (Logikoa): Konstruktorean `zuzendaria` atributuari balioa bi aldiz `izenburua`-ri esleitu

**Zer gertatu zen:**
Azterketan, `EdukiMultimedia` klaseko konstruktorean copy-paste egitean akats logiko bat egin nuen: `this.zuzendaria = zuzendaria;` lerroa idatzi beharrean, `this.izenburua = izenburua;` **birritan** idatzi nuen. Ondorioz, `zuzendaria` atributuak **inoiz ez zuen bere balioa jasotzen** — beti `null` izaten zen.

**Kodea ZUZENDU AURRETIK (nire azterketa gaizki eginda):**
```java
// ❌ GAIZKI — izenburua birritan esleituta, zuzendaria falta!
public EdukiMultimedia(String izenburua, String zuzendaria, int argitaratzeUrtea,
                       int iraupenaMinutuak, String adinKalifikazioa,
                       int balorazioak, int balorazioKopurua) {
    this.izenburua = izenburua;
    this.izenburua = izenburua;       // ← AKATS LOGIKOA! Birritan berdin!
    //    ↑ Hemen this.zuzendaria = zuzendaria; egon behar zuen
    this.argitaratzeUrtea = argitaratzeUrtea;
    this.iraupenaMinutuak = iraupenaMinutuak;
    this.adinKalifikazioa = adinKalifikazioa;
    this.balorazioak = balorazioak;
    this.balorazioKopurua = balorazioKopurua;
}
```

**Kodea ZUZENDU ONDOREN:**
```java
// ✅ ONDO — Atributu bakoitzari bere balioa esleitzen zaio
public EdukiMultimedia(String izenburua, String zuzendaria, int argitaratzeUrtea,
                       int iraupena, String adinKalifikazioa) {
    this.izenburua = izenburua;
    this.zuzendaria = zuzendaria;       // ← ZUZENDUTA! Orain ondo esleituta
    this.argitaratzeUrtea = argitaratzeUrtea;
    this.iraupena = iraupena;
    this.adinKalifikazioa = adinKalifikazioa;
    this.balorazioak = new int[100];
    this.balorazioKopurua = 0;
}
```

> [!CAUTION]
> **Zergatik da akats arriskutsua?** Akats logiko honek **ez du konpilazio-errorerik** sortzen — sintaxi aldetik zuzena da `this.izenburua = izenburua;` birritan idaztea. Baina exekuzioan:
> - `zuzendaria` beti `null` izango da, inoiz ez zaiolako balioa ematen.
> - Edukien informazioa pantailaratzean (`informazioaErakutsi()` edo `toString()`), zuzendari-eremuan `null` agertuko da.
> - Hau **copy-paste arazo tipikoa** da, konpilatzaileak ez duelako detektatzen eta debugger-arekin edo probakekin soilik aurkitzen da.
>
> Akats honek erakusten du **kode-berrikusketa** eta **probaketak** (testing) ezinbestekoak direla programazioan.

> [!TIP]
> **Bideoan erakusteko estrategia:** Ireki gaizki egindako `EdukiMultimedia.java` eta ondo egindakoa elkarren ondoan (Split Editor). Seinale itzazu bi lerroak eta azaldu nola copy-paste baten ondorioz `zuzendaria` galdu zen. Hau edozein programatzaileri gerta dakioke, baina garrantzitsua da konturatzea eta zuzentzea.

---

## 2. Debugger-aren Erabilera eta Polimorfismoa (2 minutu)

Atal hau bideo-defentsaren **zatirik garrantzitsuena** da (4 puntu). Debugger-a erabiliz polimorfismoa zuzenean erakutsi behar duzu.

### 2.1 Breakpoint-a jartzea

Jarri breakpoint bat `Plataforma.java` fitxategian, `Irabaziak()` metodoaren barruan, `batura += edukiak[i].kostua();` lerroan (78. lerroa).

```java
// Plataforma.java — Irabaziak() metodoa
public double Irabaziak() {
    double batura = 0;
    for (int i = 0; i < edukiKopurua; i++) {
        batura += edukiak[i].kostua();  // ← BREAKPOINT HEMEN! 🔴
    }
    return batura;
}
```

![Plataforma.java — Irabaziak() breakpoint-ekin](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\plataforma_code_1775918194166.png)

> [!TIP]
> Eclipse-n breakpoint bat jartzeko: egin klik bikoitz lerroen zenbakiaren ezkerraldean (marjina gris ilunagatik). Puntu gorri bat agertuko da.

### 2.2 Debug moduan exekutatu — Pausoz pausoko prozesua

Honela egin behar duzu bideoan:

#### 1️⃣ **Debug As > Java Application** exekutatu
- Menuan eskumako botoiarekin klikatu `Main.java` → `Debug As` → `Java Application`.
- Edo `F11` sakatu.

#### 2️⃣ **Programaren menuan 5. aukera hautatu**
Kontsolan idatzi `5` (Diru-sarrerak kalkulatu) eta Enter sakatu.

#### 3️⃣ **Breakpoint-ean gelditu**
Programak automatikoki geldituko da `batura += edukiak[i].kostua();` lerroan.

#### 4️⃣ **Variables panela aztertu**
Debugger-aren Variables ikuspegian ikusiko duzuna:
- `i = 0` → Lehenengo iterazioa
- `edukiak[0]` → **Filma** motako objektua ("Inception")
- `batura = 0.0` → Oraindik ez da ezer batuta

#### 5️⃣ **"Step Into" (F5) sakatu** ← **GARRANTZITSUENA!**
`edukiak[i].kostua()` lerroan Step Into sakatzean:

```
edukiak[0] → motako objektu erreala: Filma
    ↓ Step Into (F5)
Java-k "jauzi" egiten du → Filma.kostua() metodora!
```

**Bideoan erakutsi:**
- IDE-an `Filma.java` fitxategia irekiko da automatikoki
- `double k = 3.99;` lerroan kokatuko da
- Hurrengo iterazioan (`i = 1`), `Telesaila.kostua()` metodora joango da
- Eta `i = 3`-n, `Dokumentala.kostua()` metodora!

![Debugger polimorfismoa erakusten](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\debugger_polimorfismoa_1775918245417.png)

### 2.3 Azalpena esateko gidoia (bideorako)

> [!IMPORTANT]
> **Bideoan esan beharreko azalpen teorikoa:**
>
> *"Hau **Polimorfismoari** esker gertatzen da. Objektuak `EdukiMultimedia` motako array batean egon arren, Java-k exekuzio-denboran (runtime) badaki objektu bakoitzaren mota erreala zein den — bat `Filma` da, bestea `Telesaila`, eta hirugarrena `Dokumentala`. Horregatik, `kostua()` metodoa deitzean, Java-k bakoitzari dagokion metodo espezifikoa exekutatzen du, eta ez metodo bakarra:*
> - *`edukiak[0].kostua()` → `Filma.kostua()` exekutatzen da (3.99€ + gehigarriak)*
> - *`edukiak[1].kostua()` → `Telesaila.kostua()` exekutatzen da (2.99€ × denboraldiak + gehigarriak)*
> - *`edukiak[3].kostua()` → `Dokumentala.kostua()` exekutatzen da (1.50€ + 0.50€ Natura bada)*
>
> *Hau posiblea da `kostua()` metodoa `abstract` delako `EdukiMultimedia` klase abstraktuan, eta klase ume bakoitzak bere inplementazio propioa duelako."*

### 2.4 Polimorfismoaren diagrama

```
EdukiMultimedia[] edukiak = new EdukiMultimedia[50];
                    │
    ┌───────────────┼───────────────┬───────────────┐
    │               │               │               │
edukiak[0]      edukiak[1]      edukiak[2]      edukiak[3]
  Filma          Telesaila        Filma        Dokumentala
"Inception"    "Breaking Bad"  "Toy Story"    "Our Planet"
    │               │               │               │
 .kostua()       .kostua()       .kostua()       .kostua()
    ↓               ↓               ↓               ↓
  5.49€           16.95€          5.49€           2.00€
(Filma.java)  (Telesaila.java) (Filma.java) (Dokumentala.java)
```

> [!NOTE]
> Java-k **late binding** (lotura berantiarra) erabiltzen du: konpilazio-denboran `EdukiMultimedia`-ren `kostua()` metodo abstraktua ikusten du, baina **exekuzio-denboran** objektu bakoitzaren mota erreala egiaztatzen du eta dagokion inplementazioa exekutatzen du.

---

## 3. Aldaketa Zuzenean (1-2 minutu)

### 3.1 Hasierako egoera erakutsi

Exekutatu programa eta hautatu 5. aukera (`Diru-sarrerak kalkulatu`):

```
Katalogo osoa erreproduzituz lortuko liratekeen irabaziak:
29.93 €
```

### 3.2 Kodea aldatu bideoan zehar

Joan `Filma.java` klasera eta aldatu oinarrizko kostua:

```diff
@Override
public double kostua() {
-    double k = 3.99;
+    double k = 5.00;
     if (saria) {
         k += 1.00;
     }
```

### 3.3 Emaitza berria erakutsi

Gorde fitxategia, exekutatu programa berriro eta hautatu 5. aukera:

```
Katalogo osoa erreproduzituz lortuko liratekeen irabaziak:
31.95 €  (aldez aurretik: 29.93 €)
```

> [!TIP]
> **Bideoan azaldu:**
> *"Ikusi nola aldatu den emaitza: Filma bakoitzaren prezio basea 3.99€-tik 5.00€-ra igo dudanez, bi filmek (Inception eta Toy Story) 1.01€ gehiago bakoitzak kostatu dute, eta beraz irabazi totalak ere igo dira. Hau erakusten du nola kodean egindako aldaketa txiki batek programa osoan eragina duen."*

---

## 4. Bideo-Grabazioaren Gidoia — Kronometroa

Bideoak **5 minutu** izan behar ditu. Hona hemen denbora-banaketa gomendatua:

| Denbora | Atala | Zer egin |
|---|---|---|
| 0:00 - 0:30 | 🎬 Sarrera | "Kaixo, azterketa honen bideo-defentsa azalduko dut. Proiektua streaming plataforma bat da, OBP printzipioekin garatua." |
| 0:30 - 1:30 | 🐛 1. Akatsa | Erakutsi `balorazioak` atributua `int` bezala definitu nuela `int[]` array beharrean. Azaldu zergatik array bat behar den balorazioak gordetzeko eta batezbestekoa kalkulatzeko. |
| 1:30 - 2:30 | 🐛 2. Akatsa | Erakutsi konstruktorean `this.izenburua = izenburua` birritan idatzi nuela, `this.zuzendaria = zuzendaria` beharrean. Azaldu nola copy-paste akats logikoak `null` balioak sortzen dituen. |
| 2:30 - 4:00 | 🔍 Debugger | Breakpoint jarri `Irabaziak()` metodoan. Debug moduan exekutatu. Step Into erabili polimorfismoa erakusteko. Azaldu teorikoki. |
| 4:00 - 5:00 | 🔄 Aldaketa | `Filma.kostua()` aldatu (3.99→5.00). Exekutatu berriz eta emaitza aldaketa erakutsi. |

---

## 5. Ebaluazio-Errubrika Betetzeko Aholkuak

### ✅ POO (Herentzia eta POO — 2.5p / 3p)
- Ziurtatu `extends` eta `implements` hitzak ondo ahoskatzen dituzula.
- Azaldu `abstract` klasea eta interfazearen arteko desberdintasuna.
- Aipatu `@Override` anotazioa eta zergatik erabiltzen den.

### ✅ Polimorfismoa (4p)
- Debugger-a **trebeziaz** erabili (Step Into, Variables panela).
- Argi azaldu: *"Array berean mota desberdinetako objektuak daude, eta Java-k exekuzio-denboran erabakitzen du zein metodo exekutatu."*
- `instanceof` operadorearen erabilera aipatu.

### ✅ Funtzionalitatea (2p / 3p)
- Kostu-kalkulu guztiak zuzenak direla erakutsi.
- Bilaketa eta iragazketa funtzionatzen dutela erakutsi.
- `Dokumentala` eta `Deskargagarri` berriak integratuta daudela frogatu.

### ✅ Kode Kalitatea (1p)
- Aldagai-izen deskriptiboak erabili (`izenburua`, `kostua`, `gaia`, `balorazioKopurua`).
- Indentazio garbia eta koherentea mantendu.
- Komentarioak erabilgarriak direla erakutsi.
- Pantaila garbi mantendu — behar ez dituzun fitxategiak itxi.

---

## 6. Proiektuaren Egitura Osoa — Erreferentzia

```
OBP_azterketa_Eduki_Multimedia/
├── src/
│   └── multimedia/
│       ├── EdukiMultimedia.java    — Klase abstraktua (gurasoa)
│       ├── Filma.java              — Klase umea (+ Reproduzigarri + Deskargagarri)
│       ├── Telesaila.java          — Klase umea (+ Reproduzigarri)
│       ├── Dokumentala.java        — Klase umea BERRIA (+ Reproduzigarri)
│       ├── Reproduzigarri.java     — Interfazea (jatorrizkoa)
│       ├── Deskargagarri.java      — Interfazea BERRIA
│       ├── Plataforma.java         — Kudeatzailea (array-ak)
│       └── Main.java               — Programa nagusia (menua)
├── 1_atala_kodearen_hedapena.md    — 1. Atalaren azalpena
└── 2_atala_bideo_defentsa.md       — Gida hau
```
