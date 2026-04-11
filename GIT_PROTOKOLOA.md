# OBP Multimedia Proiektua - Git Protokoloa

Dokumentu honek proiektu honetan aldaketak gordetzeko eta GitHub-era igotzeko jarraitu beharreko pauso profesionalak azaltzen ditu.

## 1. Lanerako Adarra (Branch)
Aldaketa guztiak (kode berria, akatsen konponketak, dokumentazioa...) **`ander-branch`** adarrean egingo dira lehenik. Adar nagusia (`main`) bertsio egonkorrarentzat gordeko dugu.

## 2. Aldaketak Gordetzea (Commit)
- Aldaketa bakoitzeko commit bat sortu (logikoki banatuta).
- Commit mezuak beti **euskaraz** idatzi.
- Mezuak laburrak baina deskribatzaileak izan behar dute.
- Adibidez: `git commit -m "Main klasean menu nagusia hobetu"`

## 3. GitHub-era Igotzeko Prozesua (Merge eta Sync)
Behin lana amaituta, adarrak sinkronizatu behar dira grafikoa GitHub-en modu egokian ikusteko:

1. **`ander-branch` igo**: `git push origin ander-branch`
2. **`main` adarrera pasa**: `git checkout main`
3. **Batu aldaketak**: `git merge ander-branch`
   - *Aholkua: `git merge ander-branch --no-ff` erabili daiteke "begizta" grafikoa mantendu nahi bada.*
4. **`main` igo**: `git push origin main`
5. **Sinkronizatu**: Itzuli `ander-branch`-era eta `main` bertan batu dena berdinduta geratzeko:
   - `git checkout ander-branch`
   - `git merge main`
   - `git push origin ander-branch`

## 4. .gitignore
Git-ek ez ditu konpilatutako fitxategiak (`.class`) edo Eclipse-ko karpeta binarioak (`bin/`) jarraituko. Fitxategi hauek lokalean soilik geratuko dira, proiektua garbi mantenduz.

---
*Protokolo hau Antigravity AI-ak jarraituko du automatikoki proiektu honetan.*
