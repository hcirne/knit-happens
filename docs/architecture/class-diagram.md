# Class diagram

This diagram is drawn by hand from the Java code in `backend/src/main/java/com/knithappens/` and the React code in
`frontend/src/`. When classes change, update this file and `class-diagram.png` in the same pull request.

The `Model`, `Controller` and `View` namespaces are the MVC regions. Solid arrows are "uses". The hollow
dashed arrow means "implements".

```mermaid
classDiagram
    direction LR
    namespace View {
        class ExplorePage
        class ProjectPage
        class ShareProjectPage
        class RegisterPage
        class LoginPage
        class AuthProvider
        class ApiClient {
            +apiGet()
            +apiSend()
        }
    }
    namespace Controller {
        class ProjectController {
            +feed()
            +details()
            +create()
        }
        class UploadController {
            +photo()
        }
        class AuthController {
            +register()
            +login()
            +me()
        }
        class GlobalExceptionHandler
    }
    namespace Model {
        class ProjectService {
            +feed()
            +details()
            +create()
        }
        class UserService {
            +register()
        }
        class PhotoStorage {
            <<interface>>
            +save()
            +delete()
            +load()
        }
        class LocalPhotoStorage
        class ImageType {
            <<enumeration>>
            JPEG
            PNG
            WEBP
            +detect()
        }
        class ProjectRepository {
            <<interface>>
        }
        class UserRepository {
            <<interface>>
        }
        class User {
            -username
            -email
            -passwordHash
        }
        class Project {
            -title
            -description
            -category
            +addPhoto()
        }
        class Photo {
            -fileName
            -position
        }
        class Comment {
            -body
        }
        class Category {
            <<enumeration>>
            SWEATERS
            HATS
            SOCKS
            SHAWLS
            BLANKETS
        }
    }
    ExplorePage --> ApiClient
    ProjectPage --> ApiClient
    ShareProjectPage --> ApiClient
    RegisterPage --> AuthProvider
    LoginPage --> AuthProvider
    ApiClient ..> ProjectController : HTTP JSON
    ApiClient ..> AuthController : HTTP JSON
    ApiClient ..> UploadController : HTTP
    ProjectController --> ProjectService
    UploadController --> PhotoStorage
    AuthController --> UserService
    ProjectService --> ProjectRepository
    ProjectService --> UserRepository
    ProjectService --> PhotoStorage
    ProjectService --> ImageType
    UserService --> UserRepository
    LocalPhotoStorage ..|> PhotoStorage
    ProjectRepository --> Project
    UserRepository --> User
    User "1" o-- "0..*" Project : author
    Project "1" *-- "1..5" Photo
    Project "1" o-- "0..*" Comment
    User "1" o-- "0..*" Comment : author
    Project --> Category
```
