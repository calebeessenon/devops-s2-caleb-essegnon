// Pipeline déclaratif équivalent au job Maven de l'activité S2 (bonus).
// Les noms 'JDK21' et 'Maven3' doivent correspondre à ceux déclarés dans
// Administrer Jenkins > Outils (Configuration globale des outils).
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    triggers {
        // Poll SCM : Jenkins interroge le dépôt toutes les 2 minutes environ
        pollSCM('H/2 * * * *')
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '20'))
        timestamps()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Compile') {
            steps {
                script { run('mvn -B clean compile') }
            }
        }
        stage('Test') {
            steps {
                script { run('mvn -B test') }
            }
        }
        stage('Package') {
            steps {
                script { run('mvn -B -DskipTests package') }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            echo "Build réussi pour le commit ${env.GIT_COMMIT} sur ${env.GIT_BRANCH}"
        }
        failure {
            echo 'Build en échec : consulter la console et le rapport de tests.'
        }
    }
}

// sh sous Linux/macOS, bat sous Windows
def run(String cmd) {
    if (isUnix()) { sh cmd } else { bat cmd }
}
