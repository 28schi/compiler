	# @author Serena Chi
	# @version 5/22/26
	.data
	varx: .word 0
	varignore: .word 0
	.text
	.globl main
main:
	li $v0, 1
	sw $v0 varx         # writes to memory
	subu $sp $sp 4
	sw $ra ($sp)             # push $ra onto the Stack
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	li $v0, 2
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	jal procprintSquare
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $ra ($sp)
	addu $sp $sp 4             # pop to $ra from the Stack
	sw $v0 varignore         # writes to memory
	li $v0 10
	syscall
procprintSquare:
	subu $sp $sp 4
	sw $zero ($sp)             # push $zero onto the Stack
	lw $v0 4($sp)     # load local var n
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 8($sp)     # load local var n
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	mul $v0 $t0 $v0
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 ($sp)
	addu $sp $sp 4             # pop to $v0 from the Stack
	jr $ra
