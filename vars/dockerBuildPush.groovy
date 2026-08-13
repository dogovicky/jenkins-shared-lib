// vars/dockerBuildPush.groovy
//
// Usage from a Jenkinsfile:
//   dockerBuildPush('vicky005/jenkins-flow', env.BUILD_NUMBER)
//
def call(String imageName, String tag, String credentialsId = 'dockerhub-creds') {
    def img = docker.build("${imageName}:${tag}")
    docker.withRegistry('https://registry.hub.docker.com', credentialsId) {
        img.push()
        img.push('latest')
    }
}
