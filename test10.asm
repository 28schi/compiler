	# @author Serena Chi
	# @version 5/22/26
	.data
	varf: .word 0
	varignore: .word 0
	.text
	.globl main
main:
	li $v0, 2
	sw $v0 varf         # writes to memory
	subu $sp $sp 4
	sw $ra ($sp)             # push $ra onto the Stack
	li $v0, 3
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	jal procfoo
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $ra ($sp)
	addu $sp $sp 4             # pop to $ra from the Stack
	sw $v0 varignore         # writes to memory
	lw $v0 varf     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	li $v0 10
	syscall
procfoo:
	subu $sp $sp 4
	sw $zero ($sp)             # push $zero onto the Stack
	subu $sp $sp 4
	sw $ra ($sp)             # push $ra onto the Stack
	lw $v0 8($sp)     # load local var d
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 varf     # loads variable from memory
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	jal procbar
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $ra ($sp)
	addu $sp $sp 4             # pop to $ra from the Stack
	sw $v0 varignore         # writes to memory
	lw $v0 ($sp)
	addu $sp $sp 4             # pop to $v0 from the Stack
	jr $ra
procbar:
	subu $sp $sp 4
	sw $zero ($sp)             # push $zero onto the Stack
	lw $v0 4($sp)     # load local var f
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 ($sp)
	addu $sp $sp 4             # pop to $v0 from the Stack
	jr $ra
