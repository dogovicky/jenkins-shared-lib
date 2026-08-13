// vars/resolveImageTag.groovy
//
// Usage from a Jenkinsfile:
//   def tag = resolveImageTag(params.IMAGE_TAG, env.BUILD_NUMBER)
//
def call(String paramTag, String buildNumber) {
    return paramTag?.trim() ? paramTag.trim() : buildNumber
}
