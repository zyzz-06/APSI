# Načrt za Naloga1 (rok: nedelja, 6. 12. 2026)

Delaj po vrsti od zgoraj navzdol. Vsak korak sloni na prejšnjih.

## Kako se stvari povezujejo

```text
vhodni simbol
   |
Engine0.process
   |-- 1. intercept : Engine0 (komentarji)  ->  Engine1 (bloki { })
   |-- 2. eval      : Engine1 (novi ukazi)  ->  Engine0 (stari ukazi)
   |-- 3. fallback  : Engine1 (funkcije)    ->  Engine0 (potisne na sklad)

Engine1 --> Directory --> ArrayMap (ime -> zbirka)
                              |-- ArrayStack            (as)
                              |-- ArrayQueue            (aq)
                              |-- ArrayDeque            (ad)   razširja ArrayQueue
                              |-- Directory.Function    (fun)  razširja ArrayQueue
```

- Glavni sklad (`stack`) je v `Engine0`. Poimenovane zbirke so ločene in živijo v `directory`.
- Na glavnem skladu so vedno samo nizi. Zbirka se naslavlja z imenom (nizom).

---

## Korak 0: preveri Naloga0 (pogoj za vse ostalo)

V tem repozitoriju (stanje 1. 12. 2026) Naloga0 **še ni narejena**:

- [ ] `ArrayStack`: vse metode so še `TODO`. Brez tega se `Engine0` niti ne ustvari.
- [ ] `Engine0.eval`: so samo `dup`, `swap`, `+`. Primeri iz Naloga1 potrebujejo vsaj še `pop`, `echo`, `nl`, `*`
      (in `dump`). Celoten seznam je v navodilih za Naloga0.

Če imaš Naloga0 narejeno drugje, jo najprej prenesi sem.

Preverjanje: `bash run.sh test-zbirke ArrayStack`

## Korak 0b: priprava testov

- [ ] Ustvari mapo `navodila/` in v `navodila/Naloga1.md` prilepi celotno besedilo navodil (z bloki kode).
      Brez tega `test-primeri` nima česa preverjati.
- [ ] Preveri, da imaš v Git Bash na voljo `javac`, `java` in `python3`.

---

## Korak 1: `izvedbe/ArrayQueue` (krožno polje)

**Atributi** (naj bodo `protected`, ker jih bo uporabljal `ArrayDeque`):
- polje elementov,
- indeks začetka vrste,
- število elementov.

**Ideja:** logični indeks *i* (0 = začetek vrste) se preslika v fizično mesto v polju: začetek plus *i*,
po modulu dolžine polja. To preslikavo potrebuješ povsod, zato je smiselna pomožna metoda.

**Opozorilo:** generičnega polja tipa `T` v Javi ne moreš ustvariti neposredno. Spomni se, kako se to reši.

| metoda | kaj naredi | napaka |
|---|---|---|
| konstruktor | pripravi polje velikosti capacity | |
| `isEmpty`, `isFull`, `count` | iz števila elementov | |
| `clear` | ponastavi števce, O(1) | |
| `enqueue` | zapiše na mesto za zadnjim elementom | polna |
| `front` | vrne element na začetku | prazna |
| `dequeue` | vrne začetni element, začetek premakne naprej (krožno) | prazna |
| `get`, `set` | po logičnem indeksu | i < 0 ali i >= count |
| `contains` | pregleda samo veljavne elemente, primerja po vsebini | |
| `toString` | od začetka do konca, s presledki, brez presledka na koncu; prazna = prazen niz | |

Napaka vedno pomeni `CollectionException`.

- [ ] Napisano
- [ ] `bash run.sh test-zbirke ArrayQueue`

## Korak 2: `izvedbe/ArrayDeque`

- [ ] Spremeni glavo razreda, da **razširja** `ArrayQueue<T>` in hkrati uresničuje `Deque<T>`.
- [ ] Konstruktor samo pokliče konstruktor nadrazreda.
- [ ] Iz predloge **izbriši** vse metode, ki jih že podeduješ (drugače ostanejo `TODO` in prekrijejo podedovane).
- [ ] Napiši samo tri nove:

| metoda | kaj naredi | napaka |
|---|---|---|
| `enqueueFront` | začetek premakne za eno nazaj (krožno) in tja zapiše | polna |
| `back` | vrne zadnji element (logični indeks count minus 1) | prazna |
| `dequeueBack` | vrne zadnji element in zmanjša števec | prazna |

**Past:** pri premiku začetka nazaj lahko dobiš negativno število. Operator `%` v Javi tega ne popravi sam.

- [ ] `bash run.sh test-zbirke ArrayDeque`

## Korak 3: `izvedbe/ArrayMap`

**Atributi:** polje ključev, polje vrednosti (isti indeks = isti par), število parov.

**Pomožna metoda:** poišče indeks ključa in vrne posebno vrednost, če ga ni. Uporabijo jo `contains`, `put`,
`get` in `remove`.

| metoda | kaj naredi | napaka |
|---|---|---|
| `put` | če ključ obstaja, prepiše vrednost (tudi če je slovar poln); sicer doda par na konec | poln in ključa ni |
| `get` | vrne vrednost | ključa ni |
| `remove` | odstrani par in zapolni luknjo (vrstni red ni pomemben) | ključa ni |
| `contains` | išče med **ključi** | |
| `containsValue` | išče med **vrednostmi** | |
| `toString` | izpiše **ključe**, ločene s presledkom | |
| `isEmpty`, `isFull`, `count`, `clear` | kot običajno | |

Nize primerjaj po vsebini, ne po referenci.

- [ ] Napisano
- [ ] `bash run.sh test-zbirke ArrayMap`

---

## Korak 4: `stroj/Directory`

Razred `Function` je že napisan, ne spreminjaj ga.

| metoda | kaj naredi | uporablja |
|---|---|---|
| konstruktor | ustvari `ArrayMap` za count zbirk, shrani capacity | |
| `exists` | ali je ime med ključi | `ArrayMap.contains` |
| `get` | vrne zbirko | `ArrayMap.get` (izjemo sproži sam) |
| `indexed` | isto kot `get`, le pretvorjeno v `Indexed<String>` | `get` |
| `isFunction` | obstaja **in** je tipa `Function`; za neobstoječe ime vrne false, brez izjeme | `exists`, `get` |
| `create` | glede na type naredi novo zbirko in jo da v slovar (obstoječo nadomesti) | `ArrayMap.put` |
| `store` | sklad: `push`; sicer: `enqueue` | `get`, `instanceof` |
| `load` | sklad: `pop`; sicer: `dequeue`; vrne element | `get`, `instanceof` |
| `loadLast` | sklad: `pop`; dvostrana vrsta: `dequeueBack` | `get`, `instanceof` |
| `storeFront` | `enqueueFront` na dvostrani vrsti | `get` |
| `loadBack` | `dequeueBack` na dvostrani vrsti | `get` |
| `swap` | prebere elementa i in j ter ju zapiše zamenjana | `indexed` |

**Tipi v `create`:** `as` sklad, `aq` vrsta, `ad` dvostrana vrsta, `fun` funkcija. Neznan tip: `CollectionException`.
`ls`, `lq`, `ld` so šele Naloga2.

**Pomni:** `ArrayDeque` in `Function` sta tudi `ArrayQueue` in `Queue`. Zato je dovolj vprašati "ali je sklad".

- [ ] Napisano
- [ ] `bash run.sh build`

---

## Korak 5: `stroj/Engine1.eval` (ukazi)

Pravilo: argumente jemlješ s sklada **od zadnjega proti prvemu**. Za števila je `popInt()`.
Vse, česar ne prepoznaš, predaj `super.eval`.

| ukaz | s sklada vzameš (po vrsti) | kaj narediš | na sklad daš |
|---|---|---|---|
| `as`, `aq`, `ad`, `fun` | p | `directory.create` (tip je kar ime ukaza) | p |
| `clear` | p | izprazni zbirko | nič |
| `count` | p | preštej | n |
| `contains` | p, x | preveri | 1 ali 0 |
| `dumpc` | p | izpiši `toString` zbirke in novo vrstico | nič |
| `store` | p, x | `directory.store` | nič |
| `load` | p | `directory.load` | x |
| `storen` | n, p, nato n-krat x | n-krat: vzemi x in ga shrani | nič |
| `loadn` | n, p | n-krat: naloži element | n elementov |
| `storefront` | p, x | `directory.storeFront` | nič |
| `loadback` | p | `directory.loadBack` | x |
| `get` | i, p | element na indeksu i (zbirka ostane enaka) | x |
| `set` | i, p, x | zamenjaj element na indeksu i | nič |

- [ ] V konstruktorju je `directory` že ustvarjen, nič ne dodajaj.
- [ ] Najprej naredi `as`, `aq`, `ad`, `dumpc`, `store`, da imaš s čim testirati, nato ostalo.

Hiter preizkus: `bash run.sh run 1 <<< "1 2 3 s as 3 storen s dumpc"` mora izpisati `3 2 1`.

## Korak 6: bloki, `Engine1.intercept`

**Nov atribut:** ime zbirke, ki jo trenutno polniš (ali oznaka, da nisi v bloku).

Vrstni red preverjanj je pomemben:
1. Najprej `super.intercept`. Če je simbol obdelal (komentar), si končal.
2. Če si v bloku: `}` blok zaključi; vsak drug simbol shrani v zbirko (`directory.store`), natanko tak, kot je.
3. Če nisi v bloku in je simbol `{`: s sklada vzemi ime in začni blok.
4. Sicer vrni false.

V primerih 2 in 3 vrneš true, da se simbol ne izvede. `{` ime **porabi**.

- [ ] Napisano
- [ ] `bash run.sh run 1 <<< "q aq { 1 dup + } q dumpc"` izpiše `1 dup +`

## Korak 7: funkcije, `Engine1.fallback`

1. Če je simbol ime funkcije (`directory.isFunction`): po vrsti od indeksa 0 do konca preberi simbole telesa
   in vsakega obdelaj.
2. Sicer predaj `super.fallback`.

Premisli:
- Telo **beri**, ne jemlji ven. Funkcijo moraš znati poklicati večkrat.
- Simbol iz telesa mora iti skozi vse tri korake obdelave, ne samo skozi ukaze. Katera metoda to naredi?
- `'ime` ni ime funkcije, zato samo potisne ime na sklad (to že dela `Engine0`).

Preizkus: `bash run.sh run 1 <<< "kvadrat fun { dup * } kub fun { dup kvadrat * } 3 kub echo nl"` izpiše `27`.

---

## Korak 8: zaključek

- [ ] `bash run.sh test-zbirke ArrayStack ArrayQueue ArrayDeque ArrayMap`
- [ ] `bash run.sh test-primeri 1`
- [ ] `bash run.sh pripravi-oddajo` (nastane `out/Skladkulator.java`)
- [ ] commit

## Predlagan urnik

| dan | koraki |
|---|---|
| torek, sreda | 0, 0b, 1, 2 |
| četrtek | 3, 4 |
| petek | 5 |
| sobota | 6, 7 |
| nedelja | 8 in rezerva |

## Pogoste pasti

- Napačen vrstni red jemanja argumentov s sklada.
- Pozabljen `super.eval`, `super.intercept` ali `super.fallback`.
- Simboli v ukazni vrstici morajo biti ločeni s presledki, tudi `{` in `}`.
- Primerjava nizov z `==`.
- `ArrayDeque` obdrži metode `TODO` iz predloge, ki prekrijejo podedovane.
