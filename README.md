# gh-exporter

## Endpoint

```
GET /users/{username}/repos
```

### 200 OK

```json
[
  {
    "repositoryName": "hello-world",
    "ownerLogin": "octocat",
    "branchList": [
      { "name": "main",    "lastCommitSha": "abc123" },
      { "name": "develop", "lastCommitSha": "def456" }
    ]
  }
]
```

Only repositories where `fork == false` are returned.

### 404 Not Found

Returned when the GitHub user does not exist.

```json
{
  "status": 404,
  "message": "GitHub user 'ghost' was not found"
}
```

## Configuration

`application.properties`:

```
github.api.base-url=https://api.github.com
```

Override this property to point the client at a different host (e.g. a local WireMock instance in tests).

## Build & run

```
./gradlew bootRun
./gradlew test
```

Requires JDK 25.