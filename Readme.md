# Bankovní systém

## Úvod

Tento projekt představuje část softwaru bankovního systému, který byl úspěšně implementován. Program umožňuje klientům vykonávat různé úkony, jako je prohlížení profilu a bankovních účtů. Současně obsahuje funkcionality určené pro další rozvoj aplikace, včetně přípravy na implementaci funkcí bankéře.

## Použité vzory

V našem projektu jsme využili následující designové vzory:

- Iterator
- Observer
- State
- Strategy
- Template Method
- Visitor
- Factory Method
- Singleton
- Adapter

Tyto vzory značně usnadňují rozvoj aplikace a její schopnost doplňovat nové funkcionality.

## Příklad použití

Pro lepší pochopení fungování naší aplikace si můžete prohlédnout soubor "Simulation". V tomto souboru jsou v komentářích popsány scénáře aplikace. Chcete-li spustit konkrétní scénář, je třeba odkomentovat příslušný úsek kódu, doplnit potřebné údaje (pokud je to nutné) a spustit příslušnou třídu.

## Simulace databáze

Pro simulaci databáze jsme využili JSON soubory, které obsahují hotová data. Samozřejmě máte také možnost přidat vlastní data do těchto souborů.

## Validace dat

Data jsou validována pouze pro část týkající se softwaru, konkrétně pro případy, kdy klient chce poslat peníze ze svého účtu na stejný účet. Validace jiných scénářů, které by byly prováděny v GUI nebo kontrolérech, nebyly zahrnuty.

## Další informace

Use Case diagram a UML diagramy jsou k dispozici na našem GitLabu pro detailnější přehled nad strukturou aplikace.
