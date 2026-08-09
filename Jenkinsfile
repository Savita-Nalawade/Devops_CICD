pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3.9.16'
    }
    environment {
        DOCKERHUB_USERNAME = "savitanalawade"
        IMAGE_NAME = "docker-image"
    }

    stages {

        stage('Code Compilation') {
                    steps {
                        echo 'Code Compilation is In Progress!'
                        sh 'mvn clean compile'
                        echo 'Code Compilation is Completed Successfully!'
                    }
                }

        stage('Code Package') {
                     steps {
                         echo 'Creating WAR Artifact'
                         sh 'mvn clean package'
                         echo 'Artifact Creation Completed'
                     }
                 }

        stage('Unit Tests') {
                    steps {
                        sh 'mvn test'
                    }
                }
        stage('Build Docker Image') {
            steps {
                echo "Starting Building Docker Image"
                sh 'docker build -t $DOCKERHUB_USERNAME/$IMAGE_NAME:${env.BUILD_NUMBER} .'
                echo 'Docker Image Build Completed'
            }
        }
        stage(' Docker-image push to Docker Hub') {
                   steps {
                      script {
                         withCredentials([usernamePassword(
                                     credentialsId: 'dockerhubCred',
                                     usernameVariable: 'DOCKERHUB_USERNAME',
                                     passwordVariable: 'DOCKER_PASS'
                                 )])
                         {
                         sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKERHUB_USERNAME" --password-stdin'
                         //sh 'docker login docker.io -u $DOCKERHUB_USERNAME -p ${dockerhubCred}'
                         echo "Push Docker Image to DockerHub : In Progress"
                         sh 'docker push $DOCKERHUB_USERNAME/$IMAGE_NAME:${env.BUILD_NUMBER}'
                         echo "Image is pushed to DockerHub successfully"
                         }
                      }
                    }
                   }
    }

    post {
        success {
            echo 'Pipeline executed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}