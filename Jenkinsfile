pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'jakdevops'
        DOCKER_TAG   = 'latest'
    }

    stages {
        stage('Checkout') {
            steps {
                git url: 'https://github.com/jakich812/jakpipe.git', branch: 'main'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                bat "docker build -t %DOCKER_IMAGE%:%DOCKER_TAG% ."
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Push') {
            steps {
                // Используем Jenkins credentials через ID
                withCredentials([usernamePassword(
                    credentialsId: 'sha256:b2e0fa1ec5eb73bf896c13489ccaf7feb9e0f8e744f63a4305d10a38c84be4a2', 
                    usernameVariable: 'DOCKER_USERNAME', 
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    // Логинимся через password-stdin, безопасно
                    bat 'echo %DOCKER_PASSWORD% | docker login -u %DOCKER_USERNAME% --password-stdin'
                    // Пушим образ
                    bat "docker push %DOCKER_IMAGE%:%DOCKER_TAG%"
                }
            }
        }
    }

    post {
        always {
            echo 'Pipeline finished'
        }
        success {
            echo 'Build and Push successful!'
        }
        failure {
            echo 'Something went wrong...'
        }
    }
}