# TP-Biblio-Architecture

M1 DEVFLSK Architecture Logicielle  
© 2025 Caplogy. All rights reserved.

## Comment lancer

Compilez tous les fichiers Java :
```
javac $(Get-ChildItem -Recurse -Include *.java | Select-Object -ExpandProperty FullName)
```

Lancez l'application :
```
java -cp . com.bibliotheque.archiservice.app.App
```

## Patterns utilisés

| Pattern | Classe/Ligne | Lien |
|---------|--------------|------|
| Singleton | LibraryMemory.java:15 | https://refactoring.guru/design-patterns/singleton |
| Builder | Book.java:15 | https://refactoring.guru/design-patterns/builder |
| Repository | BookRepository.java:5, BookRepositoryImpl.java:8 | https://martinfowler.com/eaaCatalog/repository.html |
| Service Layer | BookService.java:9, LoanService.java:11 | https://martinfowler.com/eaaCatalog/serviceLayer.html |
| DTO | BookDTO.java:4, LoanDTO.java:4 | https://martinfowler.com/eaaCatalog/dataTransferObject.html |
| Observer | LoanPublisher.java:7 | https://refactoring.guru/design-patterns/observer |
| Strategy | NotificationStrategy.java:4, ConsoleNotificationStrategy.java:3, EmailNotificationStrategy.java:3 | https://refactoring.guru/design-patterns/strategy |
| Factory Method | NotificationFactory.java:8 | https://refactoring.guru/design-patterns/factory-method |

## Captures d'écran

### Menu principal
![Menu principal](screenshot1.png)

### Emprunt d'un livre
![Emprunt](screenshot2.png)

### Liste des emprunts
![Liste emprunts](screenshot3.png)