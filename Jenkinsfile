pipeline {
    agent {
        docker {
            image 'prabhu2829/maven-docker-agent:v1'
            label 'wsl-linux'
            args '--user root -v /var/run/docker.sock:/var/run/docker.sock' // mount Docker socket to access the host's Docker daemon
        }
    }

    environment {
        APP_NAME = 'CHRISTMAS CAFE APP'
        DOCKER_IMAGE = 'prabhu2829/christmas-cafe'
        DOCKER_CREDENTIALS = 'dockerhub-credentials'
        IMAGE_TAG = "${BUILD_NUMBER}"
    }

    stages {

        stage('Init') {
            steps {
                script {
                    echo "Initializing ${APP_NAME}"
                }
            }
        }

        stage('Docker Build & Push') {
            steps {
                script {

                    withCredentials([
                        usernamePassword(
                            credentialsId: "${DOCKER_CREDENTIALS}",
                            usernameVariable: 'DOCKER_USER',
                            passwordVariable: 'DOCKER_PASS'
                        )
                    ]) {
                        sh '''
                            echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        '''

                        sh """
                            docker build -t ${DOCKER_IMAGE}:${IMAGE_TAG} .
                            docker push ${DOCKER_IMAGE}:${IMAGE_TAG}
                        """

                        sh 'docker logout'
                    }

                }
            }
        }

    }

    post {
        always {
            echo "${APP_NAME}"
        }
        success {
            echo 'Deployment successful!'
        }
        failure {
            echo 'Deployment failed!'
        }
    }
}
