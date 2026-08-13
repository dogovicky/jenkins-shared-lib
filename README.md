# jenkins-shared-lib

Reusable Jenkins Pipeline steps.

## Steps

- `dockerBuildPush(imageName, tag, credentialsId='dockerhub-creds')` — builds and pushes a Docker image, tagged both with the given tag and `latest`.
- `resolveImageTag(paramTag, buildNumber)` — returns `paramTag` if non-blank, else falls back to `buildNumber`. Null-safe.

## Using this library

In a consuming Jenkinsfile:

```groovy
@Library('jenkins-shared-lib') _

pipeline {
    agent none
    parameters {
        string(name: 'IMAGE_TAG', defaultValue: '', description: 'Leave blank to use BUILD_NUMBER')
    }
    stages {
        stage('Docker Build & Push') {
            agent any
            steps {
                script {
                    def tag = resolveImageTag(params.IMAGE_TAG, env.BUILD_NUMBER)
                    dockerBuildPush('vicky005/jenkins-flow', tag)
                }
            }
        }
    }
}
```

## Registering with Jenkins

Manage Jenkins → System → Global Pipeline Libraries → Add:
- Name: `jenkins-shared-lib`
- Default version: `main` (or a tag once you start versioning releases)
- Retrieval method: Modern SCM → Git → this repo's URL
