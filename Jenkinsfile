pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'jakdevops'
        DOCKER_TAG   = 'latest'
        // Добавьте переменную для вашего логина Docker Hub
        DOCKER_REPO_USER = 'jakich' 
    }

    stages {
        // ... (Стадии Checkout, Build, Docker Build, Test остаются без изменений) ...

        stage('Push') {
            steps {
                // Используем Jenkins credentials через ID
                withCredentials([usernamePassword(
                    credentialsId: '220de5e9-d169-4efb-b924-081e946e972d', 
                    usernameVariable: 'DOCKER_USERNAME', 
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    
                    // 1. Логинимся через password-stdin (УЖЕ РАБОТАЕТ)
                    bat 'echo %DOCKER_PASSWORD% | docker login -u %DOCKER_USERNAME% --password-stdin'
                    
                    // 2. ТЕГИРОВАНИЕ: Переименовываем локальный образ в формат Docker Hub
                    // Новый формат: [ВАШ_ЛОГИН]/[ИМЯ_РЕПОЗИТОРИЯ]:[ТЕГ]
                    bat "docker tag %DOCKER_IMAGE%:%DOCKER_TAG% %DOCKER_REPO_USER%/%DOCKER_IMAGE%:%DOCKER_TAG%"

                    // 3. Пушим образ, используя полное имя
                    bat "docker push %DOCKER_REPO_USER%/%DOCKER_IMAGE%:%DOCKER_TAG%"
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