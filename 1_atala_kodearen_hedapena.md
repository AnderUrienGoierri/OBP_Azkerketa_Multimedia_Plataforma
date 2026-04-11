# 1. ATALA: KODEAREN HEDAPENA — Azalpen Osoa

## Enuntziatua

Azterketan erabilitako egitura OBP (Objektu Bideratutako Programazioa) printzipioekin hedatu behar da, bi elementu berri gehituz:

![Ekintza Gehigarria - Kodearen Hedapena](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ekintza_gehigarria_kodearen_hedapena.png)

### Eskakizunak:

1. **Klase Berria — `Dokumentala`**: `EdukiMultimedia` klasetik heedatu behar du, `gaia` (String) atributu espezifikoa eta `kostua()` metodoa inplementatuz.
2. **Interfaze Berria — `Deskargagarri`**: `deskargatu(): String` metodoa definitzen du, eta `Filma` klaseak inplementatu behar du.

---

## Ebaluazio Irizpideak (Bikain maila, 9-10)

![Ebaluazio Errubrika - Ekintza Gehigarria](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ebaluazioa_ekintza_gehigarria.png)

| Irizpidea                        | Pisua | Bikain (9-10)                                                                          |
| -------------------------------- | ----- | -------------------------------------------------------------------------------------- |
| **Herentzia eta POO**      | 3 p   | Klase berria eta interfazea zuzen daude.`extends` eta `implements` ondo erabilita. |
| **Polimorfismoa (Bideoa)** | 4 p   | Debugger-a trebeziaz erabiltzen du eta polimorfismoaren kontzeptua argi azaltzen du.   |
| **Funtzionalitatea**       | 2 p   | Kostu kalkulu guztiak eta metodo berriak espezifikazioaren arabera funtzionatzen dute. |
| **Kode Kalitatea**         | 1 p   | Aldagai izen deskriptiboak eta indentazio zuzena.                                      |

---

## Proiektuaren Klase-Diagrama (UML)

Lehenik eta behin, proiektuaren egitura orokorra ikus dezagun, enuntziatuan agertzen den UML diagraman oinarrituta:

![UML Klase Diagrama](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\enuntziatua_1.png)

Diagrama honetan ikusten dira:

- **`EdukiMultimedia`** → Klase abstraktua (gurasoa)
- **`Filma`** eta **`Telesaila`** → Klase umeak (**herentzia**)
- **`Reproduzigarri`** → Interfazea (**polimorfismoa**)
- **`Plataforma`** → Kudeatzailea (**array-en kudeaketa**)

Ekintza gehigarrian **bi elementu berri** gehitu ditugu:

- **`Dokumentala`** → Klase berria (EdukiMultimedia-ren umea)
- **`Deskargagarri`** → Interfaze berria (Filma klaseak inplementatzen du)

---

## 1. Klase Berria: `Dokumentala.java`

### 1.1 Herentzia — `extends EdukiMultimedia`

`Dokumentala` klaseak `EdukiMultimedia` klase abstraktutik heredatzen du. Horrek esan nahi du guraso-klaseko atributu eta metodo guztiak eskuragarri dituela.

```java
public class Dokumentala extends EdukiMultimedia implements Reproduzigarri {
    private String gaia;  // Atributu espezifikoa: "Historia", "Natura", "Zientzia"
```

> [!IMPORTANT]
> `extends EdukiMultimedia` erabiltzean, herentziaren printzipioa aplikatzen dugu: Dokumentala klaseak automatikoki jasotzen ditu `izenburua`, `zuzendaria`, `argitaratzeUrtea`, `iraupena`, `adinKalifikazioa`, `balorazioak[]` eta `balorazioKopurua` atributuak. **Ez dago berriro definitu behar**.

### 1.2 Konstruktorea — `super()` deia

Konstruktoreak guraso-klaseko konstruktoreari deitzen dio `super()` bidez, eta gero bere atributu propioa (`gaia`) hasieratzen du:

```java
public Dokumentala(String izenburua, String zuzendaria, int argitaratzeUrtea, 
                   int iraupena, String adinKalifikazioa, String gaia) {
    super(izenburua, zuzendaria, argitaratzeUrtea, iraupena, adinKalifikazioa);
    this.gaia = gaia;
}
```

> [!NOTE]
> `super(...)` deiak `EdukiMultimedia` konstruktoreari deitzen dio. Horrela, guraso-klaseko 5 atributuak (`izenburua`, `zuzendaria`, `argitaratzeUrtea`, `iraupena`, `adinKalifikazioa`) eta `balorazioak` array-a (100 tamainakoa) eta `balorazioKopurua` (0-n hasieratuta) hasieratzen dira.

### 1.3 Metodo Abstraktua inplementatu — `kostua()`

`EdukiMultimedia` klase abstraktuak `kostua()` metodo abstraktua definitzen du. Klase ume **guztiek** derrigorrez inplementatu behar dute:

```java
// EdukiMultimedia.java-n (klase abstraktua):
public abstract double kostua();
```

`Dokumentala`-ren inplementazioa:

```java
@Override
public double kostua() {
    double k = 1.50;  // Oinarrizko kostua: 1.50€
    if (gaia != null && gaia.equalsIgnoreCase("Natura")) {
        k += 0.50;    // Gaia "Natura" bada: +0.50€ gehitu
    }
    return k;
}
```

> [!TIP]
> `@Override` anotazioa erabiltzeak konpilatzaileari adierazten dio guraso-klaseko metodo bat gainidazten ari garela. Hau beste metodo gainidazketa guztietan ere erabiltzen dugu (`reproduzitu()`, `informazioaErakutsi()`, `toString()`).
>
> `equalsIgnoreCase()` erabiltzen dugu "Natura", "natura", "NATURA" — edozein formatu onartzeko.

### 1.4 Interfazea inplementatu — `Reproduzigarri`

`Dokumentala`-k ere `Reproduzigarri` interfazea inplementatzen du (`implements Reproduzigarri`), beraz `reproduzitu()` metodoa definitu behar du:

```java
@Override
public String reproduzitu() {
    return "\"" + getIzenburua() + "\" dokumentala erreproduzitzen ari da...";
}
```

### 1.5 `informazioaErakutsi()` gainidazketa

Guraso-klaseko metodoa deitzen du (`super.informazioaErakutsi()`) eta gero informazio propioa gehitzen du:

```java
@Override
public void informazioaErakutsi() {
    super.informazioaErakutsi();            // Gurasoak pantailaratzen du: izenburua, zuzendaria, urtea...
    System.out.println("Gaia: " + gaia);
    System.out.println("Kostua: " + String.format("%.2f", kostua()) + " €");
}
```

### 1.6 `toString()` metodoa

```java
@Override
public String toString() {
    return "Dokumentala: " + getIzenburua() + " (" + gaia + ")";
}
```

### 📋 Dokumentala.java — Kode osoa:

![Dokumentala.java kodea](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\dokumentala_code_1775918120375.png)

---

## 2. Interfaze Berria: `Deskargagarri.java`

### 2.1 Interfazearen definizioa

Interfaze batek kontratu bat definitzen du: metodo bat (edo batzuk) klase errealen inplementaziorik gabe. Klase batek interfaze bat inplementatzean, **derrigorrez** metodo horiek kodetu behar ditu.

```java
package multimedia;

public interface Deskargagarri {
    String deskargatu();
}
```

> [!IMPORTANT]
> Interfaze bat klase abstraktu baten antzekoa da, baina desberdintasun garrantzitsuekin:
>
> - **Interfazea**: Metodo sinadurak soilik definitzen ditu (ez dago inplementaziorik). Klase batek hainbat interfaze inplementa ditzake (`implements A, B, C`).
> - **Klase abstraktua**: Metodo abstraktuak ETA metodo normalekin (inplementazioa dutenak) nahastu daitezke. Klase batek klase abstraktu **bakarra** heredatzen du (`extends`).

### 2.2 `Filma` klasean inplementazioa

`Filma` klaseak lehendik `Reproduzigarri` interfazea inplementatzen zuen. Orain `Deskargagarri` ere gehitu diogu:

```java
public class Filma extends EdukiMultimedia implements Reproduzigarri, Deskargagarri {
    // ... atributuak eta konstruktorea ...
  
    @Override
    public String deskargatu() {
        return "Filma deskargatzen: [" + getIzenburua() + "]...";
    }
}
```

> [!NOTE]
> Java-n klase batek **hainbat interfaze** inplementa ditzake komaz bananduta (`implements Reproduzigarri, Deskargagarri`), baina klase abstraktu **bakarra** heredatu (`extends EdukiMultimedia`). Hau Java-ren herentzia anitzaren ordezko mekanismoa da.

![Deskargagarri interfazea eta Filma-ren inplementazioa](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\deskargagarri_code_1775918136727.png)

---

## 3. Main.java — Hedaketa atalak

`Main.java` fitxategian bi aldaketa nagusi egin dira ekintza gehigarria txertatzeko:

### 3.1 Hasierako datuetan Dokumentala gehitu

```java
// Dokumentala test egiteko
Dokumentala doc1 = new Dokumentala("Our Planet", "Alastair Fothergill", 2019, 50, "TP", "Natura");
netflix.EdukiaGehitu(doc1);
```

> [!TIP]
> Dokumentala mota `EdukiMultimedia` polimorfismoaren bidez kudeatu dezakegu. `Plataforma` klaseko `edukiak` array-ak `EdukiMultimedia[]` motakoa da, eta `Dokumentala` `EdukiMultimedia`-ren umea denez, array horretan gorde daiteke.

### 3.2 Menu-aukera berriak — Deskargatu (aukera 8)

```java
case 8:
    System.out.print("Sartu deskargatu nahi duzun filmaren izenburua: ");
    String izenDesk = sc.nextLine();
    EdukiMultimedia desk = netflix.EdukiaBilatu(izenDesk);
    if (desk instanceof Deskargagarri) {
        System.out.println(((Deskargagarri) desk).deskargatu());
    } else {
        System.out.println("Eduki hau ez da deskargagarria.");
    }
    break;
```

> [!IMPORTANT]
> `instanceof` operadorea erabiltzen dugu objektu bat `Deskargagarri` interfazetik inplementatzen duen ala ez egiaztatzeko. Hau **polimorfismoaren** adibide argia da:
>
> - `EdukiMultimedia` motako aldagai batetik, exekuzio-denboran egiaztatzen dugu mota erreala.
> - Cast-a (`(Deskargagarri) desk`) egiten dugu interfazeko metodoetara sartzeko.
> - Soilik `Filma` klaseak inplementatzen du `Deskargagarri`, beraz `Telesaila` eta `Dokumentala` objektuentzat "Ez da deskargagarria" erantzungo du.

### 3.3 Menuan mota berria gehitu (aukera 1 → mota 3)

```java
case 1:
    System.out.print("Mota aukeratu (1. Filma / 2. Telesaila / 3. Dokumentala): ");
    int mota = sc.nextInt();
    // ...
    } else if (mota == 3) {
        System.out.print("Gaia: ");
        String gaia = sc.nextLine();
        Dokumentala d = new Dokumentala(izenburua, zuzendaria, urtea, iraupena, adinaKalif, gaia);
        if (netflix.EdukiaGehitu(d)) {
            System.out.println("OK: Dokumentala plataforman sartu da.");
        }
    }
```

![Main.java kodea — Menu sistema](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\main_code_1775918216572.png)

---

## 4. Jatorrizko Egitura — Klase Guztien Laburpena

Ekintza gehigarriaren testuingurua ulertzeko, hona hemen jatorrizko azterketa-egituraren laburpena:

### 4.1 `EdukiMultimedia.java` — Klase Abstraktua (Gurasoa)

```java
public abstract class EdukiMultimedia {
    private String izenburua;
    private String zuzendaria;
    private int argitaratzeUrtea;
    private int iraupena;
    private String adinKalifikazioa;  // "TP", "+7", "+13", "+16", "+18"
    private int[] balorazioak;        // Array bat, gehienez 100 balorazio
    private int balorazioKopurua;     // Kontadorea

    // Konstruktorea
    public EdukiMultimedia(String izenburua, String zuzendaria, int argitaratzeUrtea, 
                           int iraupena, String adinKalifikazioa) {
        this.izenburua = izenburua;
        // ... 
        this.balorazioak = new int[100];
        this.balorazioKopurua = 0;
    }

    // Balorazioa gehitu (1-5 bitartean, array-a beteta ez badago)
    public void balorazioaGehitu(int puntuak) { ... }

    // Balorazioen batezbestekoa kalkulatu
    public double balorazioa() { ... }

    // Adin egokia ala ez erabaki
    public boolean adinerakoEgokia(int adina) { ... }

    // Informazioa pantailaratu
    public void informazioaErakutsi() { ... }

    // Metodo abstraktua: klase ume bakoitzak inplementatu behar du
    public abstract double kostua();

    public String getIzenburua() { return izenburua; }
}
```

![EdukiMultimedia.java kodea](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\edukimultimedia_code_1775918106118.png)

> [!NOTE]
> **Klase abstraktua** ezin da instantziatu (`new EdukiMultimedia(...)` ezin da egin). Klase umeak (`Filma`, `Telesaila`, `Dokumentala`) sortzen dira soilik.
>
> `balorazioaGehitu()` metodoak mugak kontrolatzen ditu: `balorazioKopurua < 100` eta `puntuak >= 1 && puntuak <= 5`. Horrela **ArrayIndexOutOfBoundsException** ez da inoiz sortuko.

### 4.2 `Filma.java` — Klase Umea

```java
public class Filma extends EdukiMultimedia implements Reproduzigarri, Deskargagarri {
    private String kategoria;  // "Akzioa", "Komedia", "Drama"...
    private boolean saria;     // Sari garrantzitsua irabazi duen

    @Override
    public double kostua() {
        double k = 3.99;                      // Oinarrizko kostua
        if (saria)          k += 1.00;        // Saria badu: +1.00€
        if (balorazioa() > 4.0) k += 0.50;   // Balorazioa > 4.0: +0.50€
        return k;
    }
}
```

![Filma.java kodea](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\filma_code_1775918154521.png)

### 4.3 `Telesaila.java` — Klase Umea

```java
public class Telesaila extends EdukiMultimedia implements Reproduzigarri {
    private int denboraldiak;
    private int atalak;
    private boolean emisioan;

    @Override
    public double kostua() {
        double k = 2.99 * denboraldiak;         // 2.99€ denboraldi bakoitzeko
        if (emisioan)       k += 1.50;           // Emisioan bada: +1.50€
        if (atalak > 50)    k += 2.00;           // 50 atal baino gehiago: +2.00€
        return k;
    }
}
```

![Telesaila.java kodea](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\telesaila_code_1775918174729.png)

### 4.4 `Reproduzigarri.java` — Interfazea

```java
public interface Reproduzigarri {
    String reproduzitu();
}
```

### 4.5 `Plataforma.java` — Kudeatzailea

```java
public class Plataforma {
    private EdukiMultimedia[] edukiak;  // Array-a, gehienez 50 eduki
    private int edukiKopurua;           // Kontadorea

    public boolean EdukiaGehitu(EdukiMultimedia edukia) { ... }
    public EdukiMultimedia EdukiaBilatu(String izenburua) { ... }
    public void EdukiaErakutsi() { ... }
    public EdukiMultimedia balorazioOnena() { ... }
    public EdukiMultimedia[] AdinerakoEgokiak(int adina) { ... }
    public double Irabaziak() { ... }
}
```

![Plataforma.java kodea](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\plataforma_code_1775918194166.png)

> [!TIP]
> `Plataforma` klaseko `edukiak` array-a `EdukiMultimedia[]` motakoa da. Hau **polimorfismoaren** gakoa da: array berean `Filma`, `Telesaila` eta `Dokumentala` objektuak gorde daitezke, eta metodo bakoitzari deitzean (`kostua()`, `informazioaErakutsi()`...) Java-k automatikoki objektu bakoitzaren mota errealari dagokion inplementazioa exekutatzen du.
>
> `AdinerakoEgokiak()` metodoa bi pasaldi egiten ditu: lehenengoan elementu egokien kopurua zenbatzen du, eta bigarrenean tamaina egokiko array berria sortzen du. **Array-aren tamaina dinamikoki** kalkulatzen da.

---

## 5. Exekuzio-Emaitza

Programak emaitza hauen antzekoa erakusten du exekutatzean:

![Kontsola irteera](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\console_output_1775918232084.png)

---

## 6. OBP Kontzeptu Nagusiak — Laburpena

### 6.1 Herentzia (`extends`)

```
EdukiMultimedia (abstraktua)
    ├── Filma
    ├── Telesaila
    └── Dokumentala   ← BERRIA
```

- Guraso-klaseko atributu eta metodo guztiak klase umeek heredatzen dituzte.
- `super(...)` erabiltzen da guraso-konstruktoreari deitzeko.
- Atributuak soilik **gurasoan** definitzen dira (`private`), ez umeetan (Variable Hiding sahiesteko).

### 6.2 Klase Abstraktua (`abstract`)

- `EdukiMultimedia` ezin da `new EdukiMultimedia(...)` bidez instantziatu.
- `abstract double kostua()` metodoa klase ume **bakoitzak** bere era propioan inplementatzen du.

### 6.3 Interfazeak (`implements`)

```
Reproduzigarri  →  reproduzitu(): String
    ├── Filma implements Reproduzigarri
    ├── Telesaila implements Reproduzigarri
    └── Dokumentala implements Reproduzigarri   ← BERRIA

Deskargagarri  →  deskargatu(): String         ← BERRIA
    └── Filma implements Deskargagarri          ← BERRIA
```

- Interfaze bat "kontratu" bat da: inplementatzen duten klase guztiek metodo hori kodetu behar dute.
- Klase batek **hainbat interfaze** inplementa ditzake.

### 6.4 Polimorfismoa

- `EdukiMultimedia[]` array batean `Filma`, `Telesaila` eta `Dokumentala` objektuak gordetzen dira.
- `edukiak[i].kostua()` deitzean, Java-k **exekuzio-denboran** erabakitzen du zein metodo exekutatu (Filma.kostua(), Telesaila.kostua() ala Dokumentala.kostua()).
- `instanceof` operadorea erabiltzen da mota erreala egiaztatzeko.

### 6.5 Array-en kudeaketa

- `edukiak = new EdukiMultimedia[50]` → Tamaina finkoko array-a.
- `balorazioak = new int[100]` → Balorazio array-a, `balorazioKopurua` kontagailuarekin.
- Mugak kontrolatzen dira `ArrayIndexOutOfBoundsException` saihesteko.
- `AdinerakoEgokiak()` metodoan array berria sortzen da tamaina dinamikoarekin.

---

## 7. Ebaluazio Orokorraren Errubrika

![Ebaluazio Errubrika Osoa](C:\Users\anurt\.gemini\antigravity\brain\e1e8abc2-d7c0-4fea-abe7-9ecc82a77ccf\ebaluazioa_bikain.png)

| # | Irizpidea                                   | Pisua | Nola betetzen da bikain mailan                                                                                                                     |
| - | ------------------------------------------- | ----- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1 | **Herentzia eta POO**                 | 2.5 p | `extends` eta `implements` ondo erabilita. Klase abstraktua eta interfazeak zuzen inplementatuta. Polimorfismoa ulertu eta aplikatuta.         |
| 2 | **Egitura Kondizionalak eta Bukleak** | 2.0 p | `for`, `if-else`, `switch` egiturak eraginkorrean erabilita. `equals()` eta `equalsIgnoreCase()` konparaketak zuzenak.                   |
| 3 | **Array-en Kudeaketa**                | 1.5 p | Array-ak zuzen kudeatuak, mugak kontrolatuak.`AdinerakoEgokiak()` metodoan tamaina dinamikoan. *Ez da ArrayIndexOutOfBoundsException sortzen*. |
| 4 | **Funtzionalitatea**                  | 3.0 p | Programa osoa eta funtzionala. Kostu-kalkuluak zuzenak. Bilaketak, iragazketak, balorazioak guztia ondo.                                           |
| 5 | **Kode Kalitatea**                    | 1.0 p | Izen deskriptiboak, indentazio zuzena, komentarioak erabilgarriak, SRP printzipioa.                                                                |
