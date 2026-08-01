pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3.9.16'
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