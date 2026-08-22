pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3.9.16'
    }
    environment {
        AWS_REGION = 'ap-south-1'
        DOCKERHUB_USERNAME = "savitanalawade"
        IMAGE_NAME = "docker-image"
        ECR_REPO = "064338742809.dkr.ecr.ap-south-1.amazonaws.com/devops_cicd"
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
                sh 'docker build -t $DOCKERHUB_USERNAME/$IMAGE_NAME:${BUILD_NUMBER} .'
                sh ' docker build -t ${ECR_REPO}:${BUILD_NUMBER} .'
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
                         sh 'docker push $DOCKERHUB_USERNAME/$IMAGE_NAME:${BUILD_NUMBER}'
                         echo "Image is pushed to DockerHub successfully"
                         }
                      }
                    }
                   }

        stage('Push to ECR') {
                    steps {
                            withCredentials([
                            [$class: 'AmazonWebServicesCredentialsBinding',
                             credentialsId: 'aws-creds']
                        ]){
                        sh """
                            aws ecr get-login-password --region ${AWS_REGION} |
                            docker login --username AWS --password-stdin ${ECR_REPO}

                            docker push ${ECR_REPO}:${BUILD_NUMBER}
                            echo "Image is pushed to AWS ECR successfully"
                        """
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