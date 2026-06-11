\# Cycle Chronicles – Analyse zu Shop.accept



\## Aufgabe 2.1: Äquivalenzklassen und Grenzwerte



Die Methode `Shop.accept(Order o)` entscheidet, ob ein neuer Reparaturauftrag angenommen wird. Der Rückgabewert ist `true`, wenn der Auftrag angenommen wird, und `false`, wenn der Auftrag abgelehnt wird.



\## Bedingungen



Ein Auftrag wird nur angenommen, wenn alle folgenden Bedingungen erfüllt sind:



1\. Das Fahrrad ist kein Gravel-Bike.

2\. Das Fahrrad ist kein E-Bike.

3\. Der Kunde hat noch keinen offenen Auftrag in der Warteschlange.

4\. Es sind aktuell höchstens vier andere offene Aufträge vorhanden. Dadurch können maximal fünf offene Aufträge gleichzeitig in der Warteschlange sein.



\## Äquivalenzklassen



\### Fahrradtyp



| Klasse | Eingabe | Erwartung |

|---|---|---|

| gültiger Fahrradtyp | `RACE`, `SINGLE\_SPEED`, `FIXIE` | Auftrag kann angenommen werden |

| ungültiger Fahrradtyp | `GRAVEL` | Auftrag wird abgelehnt |

| ungültiger Fahrradtyp | `EBIKE` | Auftrag wird abgelehnt |



\### Kunde



| Klasse | Eingabe | Erwartung |

|---|---|---|

| Kunde hat keinen offenen Auftrag | neuer Kunde | Auftrag kann angenommen werden |

| Kunde hat bereits offenen Auftrag | gleicher Kunde wie in Warteschlange | Auftrag wird abgelehnt |



\### Anzahl offener Aufträge



| Klasse | Anzahl vorhandener offener Aufträge | Erwartung |

|---|---:|---|

| leer | 0 | Auftrag kann angenommen werden |

| innerhalb Grenze | 1 bis 4 | Auftrag kann angenommen werden |

| Grenzwert | 4 vorhandene Aufträge, neuer Auftrag ist der 5. | Auftrag wird angenommen |

| über Grenze | 5 vorhandene Aufträge, neuer Auftrag wäre der 6. | Auftrag wird abgelehnt |



\## Konkrete Testfälle



| Testfall | Fahrradtyp | Kunde | Vorhandene offene Aufträge | Erwartung |

|---|---|---|---:|---|

| gültiger Auftrag wird angenommen | `RACE` | Alice | 0 | `true` |

| Single-Speed wird angenommen | `SINGLE\_SPEED` | Bob | 0 | `true` |

| Fixie wird angenommen | `FIXIE` | Carla | 0 | `true` |

| Gravel-Bike wird abgelehnt | `GRAVEL` | David | 0 | `false` |

| E-Bike wird abgelehnt | `EBIKE` | Eva | 0 | `false` |

| gleicher Kunde wird abgelehnt | `RACE` | Alice | 1 Auftrag von Alice | `false` |

| fünfter Auftrag wird angenommen | `RACE` | neuer Kunde | 4 | `true` |

| sechster Auftrag wird abgelehnt | `RACE` | neuer Kunde | 5 | `false` |



\## Begründung für Mockito



Die Klasse `Order` ist in der Vorgabe noch nicht vollständig implementiert. Die Methoden `getBicycleType()` und `getCustomer()` werfen aktuell eine `UnsupportedOperationException`. Deshalb werden `Order`-Objekte in den Tests mit Mockito gemockt. Die Methode `Shop.accept` selbst wird dabei nicht gemockt, sondern wirklich getestet.

