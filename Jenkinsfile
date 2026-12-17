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
        IMAGE_NAME = 'prabhu2829/christmas-cafe'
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
                        docker.withRegistry('https://index.docker.io/v1/', 'dockerhub-credentials') {
                            def dockerImage = docker.build("${IMAGE_NAME}:${IMAGE_TAG}")
                            dockerImage.push()
                    }

                }
            }
        }

        stage('Update values.yaml File') {
            steps {
                    withCredentials([string(credentialsId: 'github-helm-token', variable: 'GITHUB_TOKEN')]) {
                        sh '''
                            rm -rf christmas-cafe-helm
                            git clone https://github.com/Prabhu2802/christmas-cafe-helm.git
                            cd christmas-cafe-helm
                            git config user.email "Prabhu2802.xyz@gmail.com"
                            git config user.name "Prabhu"
                            sed -i "s/tag:.*/tag: \"${IMAGE_TAG}\"/" values.yaml
                            git add values.yaml
                            git commit -m "Update Christmas Cafe image tag to ${IMAGE_TAG}"
                            git push https://${GITHUB_TOKEN}@github.com/Prabhu2802/christmas-cafe-helm.git HEAD:main
                        '''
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
